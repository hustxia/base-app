-- 定时任务配置 测试库建表（H2 MODE=MySQL；由代码生成器 V6.7 逐表落盘，重新生成覆盖）
-- 与正式 db/*.sql 同一列模型产出；转换规则：去 ENGINE/CHARSET/表注释/ON UPDATE
CREATE TABLE IF NOT EXISTS aud_scheduled_task (
  id bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  task_name varchar(64) DEFAULT NULL COMMENT '任务名称',
  task_code varchar(64) DEFAULT NULL COMMENT '任务编码',
  cron varchar(64) DEFAULT NULL COMMENT 'Cron表达式',
  status tinyint DEFAULT NULL COMMENT '状态 1启用 0停用',
  last_run_time datetime DEFAULT NULL COMMENT '上次执行时间',
  last_run_result tinyint DEFAULT NULL COMMENT '上次执行结果',
  deleted tinyint NOT NULL DEFAULT 0 COMMENT '逻辑删除',
  create_by bigint NULL COMMENT '创建人',
  create_time datetime NULL COMMENT '创建时间',
  update_by bigint NULL COMMENT '更新人',
  update_time datetime NULL COMMENT '更新时间',
  PRIMARY KEY (id)
);
