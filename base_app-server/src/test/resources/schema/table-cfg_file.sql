-- 文件与附件 测试库建表（H2 MODE=MySQL；由代码生成器 V6.7 逐表落盘，重新生成覆盖）
-- 与正式 db/*.sql 同一列模型产出；转换规则：去 ENGINE/CHARSET/表注释/ON UPDATE
CREATE TABLE IF NOT EXISTS cfg_file (
  id bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  file_name varchar(128) DEFAULT NULL COMMENT '原始文件名',
  file_path varchar(255) DEFAULT NULL COMMENT '存储路径',
  file_size bigint DEFAULT NULL COMMENT '文件大小（字节）',
  file_type varchar(32) DEFAULT NULL COMMENT '文件类型',
  biz_type varchar(32) DEFAULT NULL COMMENT '业务类型',
  biz_id bigint DEFAULT NULL COMMENT '业务ID',
  version_no int DEFAULT NULL COMMENT '版本号',
  status tinyint DEFAULT NULL COMMENT '状态',
  deleted tinyint NOT NULL DEFAULT 0 COMMENT '逻辑删除',
  create_by bigint NULL COMMENT '创建人',
  create_time datetime NULL COMMENT '创建时间',
  update_by bigint NULL COMMENT '更新人',
  update_time datetime NULL COMMENT '更新时间',
  PRIMARY KEY (id)
);
