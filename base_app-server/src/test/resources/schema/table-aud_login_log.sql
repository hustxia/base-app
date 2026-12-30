-- 登录日志 测试库建表（H2 MODE=MySQL；由代码生成器 V6.7 逐表落盘，重新生成覆盖）
-- 与正式 db/*.sql 同一列模型产出；转换规则：去 ENGINE/CHARSET/表注释/ON UPDATE
CREATE TABLE IF NOT EXISTS aud_login_log (
  id bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  username varchar(64) DEFAULT NULL COMMENT '账号',
  login_ip varchar(32) DEFAULT NULL COMMENT '登录IP',
  login_time datetime DEFAULT NULL COMMENT '登录时间',
  login_type tinyint DEFAULT NULL COMMENT '登录方式',
  success tinyint DEFAULT NULL COMMENT '是否成功',
  fail_reason varchar(255) DEFAULT NULL COMMENT '失败原因',
  deleted tinyint NOT NULL DEFAULT 0 COMMENT '逻辑删除',
  create_by bigint NULL COMMENT '创建人',
  create_time datetime NULL COMMENT '创建时间',
  update_by bigint NULL COMMENT '更新人',
  update_time datetime NULL COMMENT '更新时间',
  PRIMARY KEY (id)
);
