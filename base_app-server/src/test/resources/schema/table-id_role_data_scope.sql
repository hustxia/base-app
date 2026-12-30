-- 角色数据范围规则 测试库建表（H2 MODE=MySQL；由代码生成器 V6.7 逐表落盘，重新生成覆盖）
-- 与正式 db/*.sql 同一列模型产出；转换规则：去 ENGINE/CHARSET/表注释/ON UPDATE
CREATE TABLE IF NOT EXISTS id_role_data_scope (
  id bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  role_id bigint DEFAULT NULL COMMENT '角色ID',
  scope_type tinyint DEFAULT NULL COMMENT '范围 1全部 2本部门 3本部门及下级 4本人 5自定义',
  resource_code varchar(64) DEFAULT NULL COMMENT '资源标识',
  custom_sql text DEFAULT NULL COMMENT '自定义范围SQL',
  deleted tinyint NOT NULL DEFAULT 0 COMMENT '逻辑删除',
  create_by bigint NULL COMMENT '创建人',
  create_time datetime NULL COMMENT '创建时间',
  update_by bigint NULL COMMENT '更新人',
  update_time datetime NULL COMMENT '更新时间',
  PRIMARY KEY (id)
);
