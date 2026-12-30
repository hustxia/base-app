-- ============================================================
-- 代码生成器产出的菜单注册 SQL（三级结构：系统 → 业务域 → 页面）
-- 目标工程需存在 sys_menu / sys_role_menu（字段：parent_id,name,path,component,perms,type,sort,status,deleted）
-- 生成时间：2026-12-14 11:14:38
-- 父菜单 ID：0    授权角色 ID：1
-- ============================================================

START TRANSACTION;

-- 【一级】基础应用系统
SET @dir_sys_base_app = (SELECT id FROM sys_menu WHERE parent_id = 0 AND name = '基础应用系统' AND type = 1 AND deleted = 0 LIMIT 1);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
SELECT 0, '基础应用系统', '/base_app', NULL, NULL, 1, 1, 1, 0 FROM DUAL
WHERE @dir_sys_base_app IS NULL;
SET @dir_sys_base_app = COALESCE(@dir_sys_base_app, LAST_INSERT_ID());

-- 【二级】系统管理
SET @dir_grp_system = (SELECT id FROM sys_menu WHERE parent_id = @dir_sys_base_app AND name = '系统管理' AND type = 1 AND deleted = 0 LIMIT 1);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
SELECT @dir_sys_base_app, '系统管理', '/base_app/system', NULL, NULL, 1, 1, 1, 0 FROM DUAL
WHERE @dir_grp_system IS NULL;
SET @dir_grp_system = COALESCE(@dir_grp_system, LAST_INSERT_ID());

-- 【二级】其他
SET @dir_grp_other = (SELECT id FROM sys_menu WHERE parent_id = @dir_sys_base_app AND name = '其他' AND type = 1 AND deleted = 0 LIMIT 1);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
SELECT @dir_sys_base_app, '其他', '/base_app/other', NULL, NULL, 1, 1, 1, 0 FROM DUAL
WHERE @dir_grp_other IS NULL;
SET @dir_grp_other = COALESCE(@dir_grp_other, LAST_INSERT_ID());

-- 【二级】基础资料
SET @dir_grp_base = (SELECT id FROM sys_menu WHERE parent_id = @dir_sys_base_app AND name = '基础资料' AND type = 1 AND deleted = 0 LIMIT 1);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
SELECT @dir_sys_base_app, '基础资料', '/base_app/base', NULL, NULL, 1, 1, 1, 0 FROM DUAL
WHERE @dir_grp_base IS NULL;
SET @dir_grp_base = COALESCE(@dir_grp_base, LAST_INSERT_ID());

-- 【二级】调度作业
SET @dir_grp_dispatch = (SELECT id FROM sys_menu WHERE parent_id = @dir_sys_base_app AND name = '调度作业' AND type = 1 AND deleted = 0 LIMIT 1);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
SELECT @dir_sys_base_app, '调度作业', '/base_app/dispatch', NULL, NULL, 1, 1, 1, 0 FROM DUAL
WHERE @dir_grp_dispatch IS NULL;
SET @dir_grp_dispatch = COALESCE(@dir_grp_dispatch, LAST_INSERT_ID());

-- ===== 三级：页面 =====
-- 基础应用系统 / 系统管理 / 用户主表（id_user）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_system, '用户主表', '/base_app/system/id_user/list', 'id_user/index', 'base_app_id_user:list', 2, 1, 1, 0);
SET @menu_id_user = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_id_user, '新增', NULL, NULL, 'base_app_id_user:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_id_user, '修改', NULL, NULL, 'base_app_id_user:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_id_user, '删除', NULL, NULL, 'base_app_id_user:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_id_user, 0);

-- 基础应用系统 / 系统管理 / 用户扩展信息（id_user_profile）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_system, '用户扩展信息', '/base_app/system/id_user_profile/list', 'id_user_profile/index', 'base_app_id_user_profile:list', 2, 1, 1, 0);
SET @menu_id_user_profile = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_id_user_profile, '新增', NULL, NULL, 'base_app_id_user_profile:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_id_user_profile, '修改', NULL, NULL, 'base_app_id_user_profile:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_id_user_profile, '删除', NULL, NULL, 'base_app_id_user_profile:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_id_user_profile, 0);

-- 基础应用系统 / 其他 / 组织架构（id_org）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '组织架构', '/base_app/other/id_org/list', 'id_org/index', 'base_app_id_org:list', 2, 1, 1, 0);
SET @menu_id_org = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_id_org, '新增', NULL, NULL, 'base_app_id_org:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_id_org, '修改', NULL, NULL, 'base_app_id_org:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_id_org, '删除', NULL, NULL, 'base_app_id_org:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_id_org, 0);

-- 基础应用系统 / 其他 / 岗位主表（id_position）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '岗位主表', '/base_app/other/id_position/list', 'id_position/index', 'base_app_id_position:list', 2, 1, 1, 0);
SET @menu_id_position = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_id_position, '新增', NULL, NULL, 'base_app_id_position:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_id_position, '修改', NULL, NULL, 'base_app_id_position:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_id_position, '删除', NULL, NULL, 'base_app_id_position:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_id_position, 0);

-- 基础应用系统 / 系统管理 / 用户-组织关联（id_user_org）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_system, '用户-组织关联', '/base_app/system/id_user_org/list', 'id_user_org/index', 'base_app_id_user_org:list', 2, 1, 1, 0);
SET @menu_id_user_org = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_id_user_org, '新增', NULL, NULL, 'base_app_id_user_org:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_id_user_org, '修改', NULL, NULL, 'base_app_id_user_org:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_id_user_org, '删除', NULL, NULL, 'base_app_id_user_org:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_id_user_org, 0);

-- 基础应用系统 / 系统管理 / 用户-岗位关联（id_user_position）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_system, '用户-岗位关联', '/base_app/system/id_user_position/list', 'id_user_position/index', 'base_app_id_user_position:list', 2, 1, 1, 0);
SET @menu_id_user_position = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_id_user_position, '新增', NULL, NULL, 'base_app_id_user_position:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_id_user_position, '修改', NULL, NULL, 'base_app_id_user_position:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_id_user_position, '删除', NULL, NULL, 'base_app_id_user_position:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_id_user_position, 0);

-- 基础应用系统 / 系统管理 / 角色主表（id_role）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_system, '角色主表', '/base_app/system/id_role/list', 'id_role/index', 'base_app_id_role:list', 2, 1, 1, 0);
SET @menu_id_role = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_id_role, '新增', NULL, NULL, 'base_app_id_role:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_id_role, '修改', NULL, NULL, 'base_app_id_role:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_id_role, '删除', NULL, NULL, 'base_app_id_role:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_id_role, 0);

-- 基础应用系统 / 其他 / 权限项（id_permission）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '权限项', '/base_app/other/id_permission/list', 'id_permission/index', 'base_app_id_permission:list', 2, 1, 1, 0);
SET @menu_id_permission = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_id_permission, '新增', NULL, NULL, 'base_app_id_permission:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_id_permission, '修改', NULL, NULL, 'base_app_id_permission:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_id_permission, '删除', NULL, NULL, 'base_app_id_permission:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_id_permission, 0);

-- 基础应用系统 / 系统管理 / 角色-权限关联（id_role_permission）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_system, '角色-权限关联', '/base_app/system/id_role_permission/list', 'id_role_permission/index', 'base_app_id_role_permission:list', 2, 1, 1, 0);
SET @menu_id_role_permission = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_id_role_permission, '新增', NULL, NULL, 'base_app_id_role_permission:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_id_role_permission, '修改', NULL, NULL, 'base_app_id_role_permission:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_id_role_permission, '删除', NULL, NULL, 'base_app_id_role_permission:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_id_role_permission, 0);

-- 基础应用系统 / 系统管理 / 用户-角色关联（id_user_role）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_system, '用户-角色关联', '/base_app/system/id_user_role/list', 'id_user_role/index', 'base_app_id_user_role:list', 2, 1, 1, 0);
SET @menu_id_user_role = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_id_user_role, '新增', NULL, NULL, 'base_app_id_user_role:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_id_user_role, '修改', NULL, NULL, 'base_app_id_user_role:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_id_user_role, '删除', NULL, NULL, 'base_app_id_user_role:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_id_user_role, 0);

-- 基础应用系统 / 系统管理 / 角色数据范围规则（id_role_data_scope）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_system, '角色数据范围规则', '/base_app/system/id_role_data_scope/list', 'id_role_data_scope/index', 'base_app_id_role_data_scope:list', 2, 1, 1, 0);
SET @menu_id_role_data_scope = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_id_role_data_scope, '新增', NULL, NULL, 'base_app_id_role_data_scope:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_id_role_data_scope, '修改', NULL, NULL, 'base_app_id_role_data_scope:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_id_role_data_scope, '删除', NULL, NULL, 'base_app_id_role_data_scope:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_id_role_data_scope, 0);

-- 基础应用系统 / 其他 / 在线会话（令牌落库）（id_session）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '在线会话（令牌落库）', '/base_app/other/id_session/list', 'id_session/index', 'base_app_id_session:list', 2, 1, 1, 0);
SET @menu_id_session = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_id_session, '新增', NULL, NULL, 'base_app_id_session:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_id_session, '修改', NULL, NULL, 'base_app_id_session:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_id_session, '删除', NULL, NULL, 'base_app_id_session:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_id_session, 0);

-- 基础应用系统 / 基础资料 / 字典类型（cfg_dict_type）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_base, '字典类型', '/base_app/base/cfg_dict_type/list', 'cfg_dict_type/index', 'base_app_cfg_dict_type:list', 2, 1, 1, 0);
SET @menu_cfg_dict_type = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_cfg_dict_type, '新增', NULL, NULL, 'base_app_cfg_dict_type:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_cfg_dict_type, '修改', NULL, NULL, 'base_app_cfg_dict_type:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_cfg_dict_type, '删除', NULL, NULL, 'base_app_cfg_dict_type:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_cfg_dict_type, 0);

-- 基础应用系统 / 系统管理 / 字典项（cfg_dict_item）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_system, '字典项', '/base_app/system/cfg_dict_item/list', 'cfg_dict_item/index', 'base_app_cfg_dict_item:list', 2, 1, 1, 0);
SET @menu_cfg_dict_item = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_cfg_dict_item, '新增', NULL, NULL, 'base_app_cfg_dict_item:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_cfg_dict_item, '修改', NULL, NULL, 'base_app_cfg_dict_item:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_cfg_dict_item, '删除', NULL, NULL, 'base_app_cfg_dict_item:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_cfg_dict_item, 0);

-- 基础应用系统 / 基础资料 / 系统参数（cfg_config）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_base, '系统参数', '/base_app/base/cfg_config/list', 'cfg_config/index', 'base_app_cfg_config:list', 2, 1, 1, 0);
SET @menu_cfg_config = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_cfg_config, '新增', NULL, NULL, 'base_app_cfg_config:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_cfg_config, '修改', NULL, NULL, 'base_app_cfg_config:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_cfg_config, '删除', NULL, NULL, 'base_app_cfg_config:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_cfg_config, 0);

-- 基础应用系统 / 基础资料 / 参数分组（cfg_config_group）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_base, '参数分组', '/base_app/base/cfg_config_group/list', 'cfg_config_group/index', 'base_app_cfg_config_group:list', 2, 1, 1, 0);
SET @menu_cfg_config_group = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_cfg_config_group, '新增', NULL, NULL, 'base_app_cfg_config_group:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_cfg_config_group, '修改', NULL, NULL, 'base_app_cfg_config_group:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_cfg_config_group, '删除', NULL, NULL, 'base_app_cfg_config_group:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_cfg_config_group, 0);

-- 基础应用系统 / 其他 / 文件与附件（cfg_file）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '文件与附件', '/base_app/other/cfg_file/list', 'cfg_file/index', 'base_app_cfg_file:list', 2, 1, 1, 0);
SET @menu_cfg_file = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_cfg_file, '新增', NULL, NULL, 'base_app_cfg_file:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_cfg_file, '修改', NULL, NULL, 'base_app_cfg_file:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_cfg_file, '删除', NULL, NULL, 'base_app_cfg_file:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_cfg_file, 0);

-- 基础应用系统 / 其他 / 存储配置（cfg_storage_config）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '存储配置', '/base_app/other/cfg_storage_config/list', 'cfg_storage_config/index', 'base_app_cfg_storage_config:list', 2, 1, 1, 0);
SET @menu_cfg_storage_config = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_cfg_storage_config, '新增', NULL, NULL, 'base_app_cfg_storage_config:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_cfg_storage_config, '修改', NULL, NULL, 'base_app_cfg_storage_config:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_cfg_storage_config, '删除', NULL, NULL, 'base_app_cfg_storage_config:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_cfg_storage_config, 0);

-- 基础应用系统 / 系统管理 / 登录日志（aud_login_log）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_system, '登录日志', '/base_app/system/aud_login_log/list', 'aud_login_log/index', 'base_app_aud_login_log:list', 2, 1, 1, 0);
SET @menu_aud_login_log = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_aud_login_log, '新增', NULL, NULL, 'base_app_aud_login_log:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_aud_login_log, '修改', NULL, NULL, 'base_app_aud_login_log:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_aud_login_log, '删除', NULL, NULL, 'base_app_aud_login_log:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_aud_login_log, 0);

-- 基础应用系统 / 系统管理 / 操作日志（aud_operation_log）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_system, '操作日志', '/base_app/system/aud_operation_log/list', 'aud_operation_log/index', 'base_app_aud_operation_log:list', 2, 1, 1, 0);
SET @menu_aud_operation_log = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_aud_operation_log, '新增', NULL, NULL, 'base_app_aud_operation_log:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_aud_operation_log, '修改', NULL, NULL, 'base_app_aud_operation_log:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_aud_operation_log, '删除', NULL, NULL, 'base_app_aud_operation_log:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_aud_operation_log, 0);

-- 基础应用系统 / 系统管理 / 异常日志（aud_exception_log）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_system, '异常日志', '/base_app/system/aud_exception_log/list', 'aud_exception_log/index', 'base_app_aud_exception_log:list', 2, 1, 1, 0);
SET @menu_aud_exception_log = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_aud_exception_log, '新增', NULL, NULL, 'base_app_aud_exception_log:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_aud_exception_log, '修改', NULL, NULL, 'base_app_aud_exception_log:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_aud_exception_log, '删除', NULL, NULL, 'base_app_aud_exception_log:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_aud_exception_log, 0);

-- 基础应用系统 / 调度作业 / 定时任务配置（aud_scheduled_task）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_dispatch, '定时任务配置', '/base_app/dispatch/aud_scheduled_task/list', 'aud_scheduled_task/index', 'base_app_aud_scheduled_task:list', 2, 1, 1, 0);
SET @menu_aud_scheduled_task = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_aud_scheduled_task, '新增', NULL, NULL, 'base_app_aud_scheduled_task:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_aud_scheduled_task, '修改', NULL, NULL, 'base_app_aud_scheduled_task:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_aud_scheduled_task, '删除', NULL, NULL, 'base_app_aud_scheduled_task:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_aud_scheduled_task, 0);

COMMIT;
