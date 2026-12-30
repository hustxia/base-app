-- 角色主表 测试库建表（H2 MODE=MySQL；由代码生成器 V6.7 逐表落盘，重新生成覆盖）
-- 与正式 db/*.sql 同一列模型产出；转换规则：去 ENGINE/CHARSET/表注释/ON UPDATE
CREATE TABLE IF NOT EXISTS id_role (
  id bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  role_name varchar(64) DEFAULT NULL COMMENT '角色名称',
  role_code varchar(32) DEFAULT NULL COMMENT '角色编码',
  parent_id bigint DEFAULT NULL COMMENT '上级角色ID（继承）',
  description varchar(255) DEFAULT NULL COMMENT '角色说明',
  status tinyint DEFAULT NULL COMMENT '状态',
  deleted tinyint NOT NULL DEFAULT 0 COMMENT '逻辑删除',
  create_by bigint NULL COMMENT '创建人',
  create_time datetime NULL COMMENT '创建时间',
  update_by bigint NULL COMMENT '更新人',
  update_time datetime NULL COMMENT '更新时间',
  PRIMARY KEY (id)
);
