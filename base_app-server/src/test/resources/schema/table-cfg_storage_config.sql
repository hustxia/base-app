-- 存储配置 测试库建表（H2 MODE=MySQL；由代码生成器 V6.7 逐表落盘，重新生成覆盖）
-- 与正式 db/*.sql 同一列模型产出；转换规则：去 ENGINE/CHARSET/表注释/ON UPDATE
CREATE TABLE IF NOT EXISTS cfg_storage_config (
  id bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  storage_code varchar(32) DEFAULT NULL COMMENT '存储编码',
  storage_type varchar(16) DEFAULT NULL COMMENT '存储类型 local/oss/s3',
  endpoint varchar(255) DEFAULT NULL COMMENT '访问端点',
  bucket varchar(64) DEFAULT NULL COMMENT '桶名',
  status tinyint DEFAULT NULL COMMENT '状态',
  deleted tinyint NOT NULL DEFAULT 0 COMMENT '逻辑删除',
  create_by bigint NULL COMMENT '创建人',
  create_time datetime NULL COMMENT '创建时间',
  update_by bigint NULL COMMENT '更新人',
  update_time datetime NULL COMMENT '更新时间',
  PRIMARY KEY (id)
);
