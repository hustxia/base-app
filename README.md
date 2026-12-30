# base-app

一套"拿来即用"的通用后台基座：**身份权限 + 系统配置 + 审计日志 + 内置审批流** 四块内核能力，同时提供**单体**与**微服务**两种后端形态，配一套 Vue 3 管理前端。业务系统只需在基座之上叠加自己的业务表与页面。

- 后端：Java 21 · Spring Boot 3.2.5 · MyBatis-Plus 3.5.5 · MySQL 8
- 微服务：Spring Cloud 2023.0.1 · Spring Cloud Gateway · OpenFeign
- 前端：Vue 3.4 · Vite 5 · Element Plus 2.7 · Vue Router 4 · Vuex 4 · Axios
- 文档：SpringDoc / Swagger UI

## 三个工程

| 工程 | 定位 | 关键依赖 | 端口 |
|---|---|---|---|
| [base_app-server](base_app-server) | 单体后端，一个进程跑全量内核 | Spring Boot Web + MyBatis-Plus + POI | `8140` |
| [base_app-cloud](base_app-cloud) | 微服务后端，按域拆 5 个模块 + 网关 | Spring Cloud Gateway + OpenFeign | `8080`（网关）/ `8201` / `8202` / `8203` |
| [base_app-web](base_app-web) | 管理前端（两种后端共用） | Vue 3 + Vite + Element Plus | `9040` |

同一个前端通过 `.env.development` 的 `VITE_APP_PROXY_TARGET` 在两种后端之间切换：默认指向微服务网关 `8080`，改成 `http://127.0.0.1:8140` 即连单体版。

## 架构

```mermaid
flowchart LR
  W["base_app-web<br/>Vue 3 / Vite :9040"] -->|"/dev-api 代理"| G["base_app-gateway<br/>:8080"]
  G -->|"/id_* /sysUser /auth /flow"| I["base_app-identity :8201"]
  G -->|"/cfg_*"| C["base_app-config :8202"]
  G -->|"/aud_*"| A["base_app-audit :8203"]
  I -.->|"内部令牌 /inner/config"| C
  I -.->|"内部令牌 /inner/audit"| A
  W -.->|"可选：直连"| S["base_app-server<br/>单体 :8140"]
```

- 微服务版**单库逻辑拆分**：identity / config / audit 三个服务连同一个 `base_app` 库，不做物理分库，避免跨库事务。
- 服务间调用走 Feign 直连 + `X-Internal-Token` 内部令牌（`InnerAuthGlobalFilter` 兜底拦截 `/inner/**`），不走网关回环。

## 功能域

| 域 | 表前缀 | 表数 | 能力 |
|---|---|---|---|
| 身份权限 | `id_` | 12 | 用户主表 / 用户扩展信息 / 组织架构 / 岗位 / 用户-组织 / 用户-岗位 / 角色 / 权限项 / 角色-权限 / 用户-角色 / 角色数据范围 / 在线会话 |
| 系统配置 | `cfg_` | 6 | 字典类型 / 字典项 / 系统参数 / 参数分组 / 文件与附件 / 存储配置 |
| 审计调度 | `aud_` | 4 | 登录日志 / 操作日志 / 异常日志 / 定时任务配置 |
| 兼容层 | `sys_` | 12 | `sys_user` / `sys_role` / `sys_menu` / `sys_user_role` / `sys_role_menu` / `sys_session` / `sys_login_log` / `sys_oper_log` / `sys_dict_type` / `sys_dict_data` / `sys_flow_def` / `sys_flow_task` |

平台内核（`com.base_app.common`，单体与微服务共用同一份代码）：

| 能力 | 实现 |
|---|---|
| 统一返回体 | `Result{code,msg,data}` + `ResultCode`，前端按 `code` 判断成败 |
| 全局异常 | `GlobalExceptionHandler`（业务异常 / 参数校验 / 兜底） |
| 分页 | `MybatisPlusConfig` 分页插件 + `PageQuery` |
| 长整型精度 | `LongIdJacksonConfig`：雪花 ID 序列化为字符串 |
| 审计字段 | `AuditMetaObjectHandler` 自动填充 `createBy/updateBy/createTime/updateTime` |
| 登录上下文 | `UserContext`（ThreadLocal）+ `AuthContextFilter` |
| 接口权限点 | `ApiPermContributor` + `PermissionChecker`，`*:*:*` 超管直通 |
| 数据权限 | `DataScopeInterceptor` + `DataScopeRegistry` 按角色数据范围改写查询 |
| 会话 | `TokenStore`：token 落库 `sys_session`，24h 滑动续期，单用户互踢 |
| 登录防护 | IP+账号滑动窗口限流（默认 60s 内 5 次失败锁 300s）、密码强度策略 |
| 操作日志 | `@Log` 注解 + `LogAspect` 切面，IP 归属地优先查离线 `ip2region.db` |
| 内置流程 | `FlowService` / `BuiltinFlowService` / `FlowController`（`sys_flow_def` + `sys_flow_task`） |
| Feign | `IdentityClient` / `ConfigClient` / `AuditClient` + `InternalFeignInterceptor` |

## 目录结构

```text
base-app/
├── base_app-server/                 # 单体后端
│   ├── db/                          # 数据库脚本（建表 + 兼容层 + 菜单 + 种子）
│   └── src/main/java/com/base_app/
│       ├── controller/              # id_* / cfg_* / aud_* 全量 CRUD
│       ├── system/                  # sysUser / sysRole / sysMenu / SysDict / 日志兼容层
│       └── common/                  # auth / flow / 平台内核
├── base_app-cloud/                  # 微服务后端
│   ├── db/                          # 与单体版一致的建库脚本
│   ├── base_app-common/             # 内核 + 权限点 + Feign 客户端（被各服务依赖）
│   ├── base_app-identity/           # :8201 身份权限域 + auth / flow / sys 兼容
│   ├── base_app-config/             # :8202 配置域 + /inner/config
│   ├── base_app-audit/              # :8203 审计域 + /inner/audit
│   └── base_app-gateway/            # :8080 路由 + 内部调用令牌校验
└── base_app-web/                    # 前端
    └── src/
        ├── router/gen-routes.js     # 生成页面路由（三级：系统 → 业务域 → 页面）
        ├── views/                   # 各表 CRUD 页面 + system/{user,role,menu}
        ├── layout/                  # 侧边栏骨架
        └── utils/request.js         # token 注入 / code 判定 / 401 回登录
```

## 快速开始

### 1. 初始化数据库

```bash
mysql -uroot -p -e "CREATE DATABASE IF NOT EXISTS base_app DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci;"
mysql -uroot -p base_app < base_app-server/db/init_tables.sql      # id_* / cfg_* / aud_* 共 22 张
mysql -uroot -p base_app < base_app-server/db/init_sys_user.sql    # sys_* 兼容层建表（用户/角色/菜单/会话/日志）
mysql -uroot -p base_app < base_app-server/db/dict.sql             # 字典
mysql -uroot -p base_app < base_app-server/db/init_sys_flow.sql    # 流程表
mysql -uroot -p base_app < base_app-server/db/init_menu.sql        # 菜单与授权
mysql -uroot -p base_app < base_app-server/db/init_seed.sql        # 种子（幂等）
```

建库脚本在 `base_app-server/db` 与 `base_app-cloud/db` 下内容一致，任选其一执行。

### 2. 启动单体后端

```bash
cd base_app-server
mvn -DskipTests package
java -jar target/base_app-server.jar
```

数据库密码等本机私有配置放 `src/main/resources/application-local.yml`（已被 gitignore），也可用环境变量 `DB_URL` / `DB_USERNAME` / `DB_PASSWORD` 覆盖。

### 3. 启动微服务后端（可选）

```bash
cd base_app-cloud
mvn -DskipTests package
java -jar base_app-identity/target/base_app-identity.jar     # 8201
java -jar base_app-config/target/base_app-config.jar         # 8202
java -jar base_app-audit/target/base_app-audit.jar           # 8203
java -jar base_app-gateway/target/base_app-gateway.jar       # 8080
```

### 4. 启动前端

```bash
cd base_app-web
npm install
npm run dev      # http://127.0.0.1:9040
```

演示系统免登录：`main.js` 启动时调用 `/auth/demo-login` 自动签发会话；换正式环境时删掉该引导、接真实登录接口即可。

接口文档：单体 `http://127.0.0.1:8140/swagger-ui.html`，微服务各服务 `http://127.0.0.1:820x/swagger-ui.html`。

## 关键约定

- **返回体**：`{code, msg, data}`；`200` 成功，业务异常同样返回 HTTP 200，前端按 `code` 判定并统一提示。
- **主键**：雪花 ID（`assign_id`），出参统一转字符串，避免 JS 精度丢失。
- **逻辑删除**：全表 `deleted`，MyBatis-Plus 全局配置，业务 SQL 需显式带 `deleted = 0`。
- **权限点**：后端 `PermissionChecker` 校验，前端 `v-hasPermi="['xxx:add']"` 按钮级显隐；超管 `*:*:*` 直通。
- **`-parameters` 不能省**：两个后端 POM 都未继承 `spring-boot-starter-parent`，编译器必须带 `-parameters`，否则所有带参接口运行时 500（`Name for argument of type [X] not specified`）。
- **网关多前缀**：一条路由的多个 `Path` 前缀必须写在**同一条** `predicates` 的逗号分隔里，拆成多条等于 AND 恒假。
- **前端刷新 404**：`vite.config.js` 已内置 SPA history 回退，生产部署也请让 Nginx `try_files` 回退到 `index.html`。

## 来源

本仓库由 [Majiang CodeGen](https://github.com/hustxia/majiang-codegen) 脚手架生成（DDL → 可运行系统 → 微服务拆分 + 前端），演示"一套表结构，同时产出单体与微服务两种后端形态"。
