-- 用户主表 测试库建表（H2 MODE=MySQL；由代码生成器 V6.7 逐表落盘，重新生成覆盖）
-- 与正式 db/*.sql 同一列模型产出；转换规则：去 ENGINE/CHARSET/表注释/ON UPDATE
CREATE TABLE IF NOT EXISTS id_user (
  id bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  username varchar(64) DEFAULT NULL COMMENT '登录账号',
  real_name varchar(64) DEFAULT NULL COMMENT '姓名',
  password_hash varchar(128) DEFAULT NULL COMMENT '密码哈希',
  mobile varchar(20) DEFAULT NULL COMMENT '手机号',
  email varchar(64) DEFAULT NULL COMMENT '邮箱',
  status tinyint DEFAULT NULL COMMENT '状态 1启用 0停用',
  last_login_time datetime DEFAULT NULL COMMENT '最后登录时间',
  deleted tinyint NOT NULL DEFAULT 0 COMMENT '逻辑删除',
  create_by bigint NULL COMMENT '创建人',
  create_time datetime NULL COMMENT '创建时间',
  update_by bigint NULL COMMENT '更新人',
  update_time datetime NULL COMMENT '更新时间',
  PRIMARY KEY (id)
);
