-- 系统参数 测试库建表（H2 MODE=MySQL；由代码生成器 V6.7 逐表落盘，重新生成覆盖）
-- 与正式 db/*.sql 同一列模型产出；转换规则：去 ENGINE/CHARSET/表注释/ON UPDATE
CREATE TABLE IF NOT EXISTS cfg_config (
  id bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  config_key varchar(64) DEFAULT NULL COMMENT '参数键',
  config_value varchar(255) DEFAULT NULL COMMENT '参数值',
  config_group varchar(64) DEFAULT NULL COMMENT '参数分组',
  value_type tinyint DEFAULT NULL COMMENT '值类型 1字符串 2数字 3布尔',
  encrypted tinyint DEFAULT NULL COMMENT '是否加密',
  status tinyint DEFAULT NULL COMMENT '状态',
  deleted tinyint NOT NULL DEFAULT 0 COMMENT '逻辑删除',
  create_by bigint NULL COMMENT '创建人',
  create_time datetime NULL COMMENT '创建时间',
  update_by bigint NULL COMMENT '更新人',
  update_time datetime NULL COMMENT '更新时间',
  PRIMARY KEY (id)
);
