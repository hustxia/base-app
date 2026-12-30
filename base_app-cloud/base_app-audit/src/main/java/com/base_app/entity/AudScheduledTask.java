package com.base_app.entity;

import java.time.LocalDateTime;

import com.baomidou.mybatisplus.annotation.TableName;
import com.base_app.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 定时任务配置
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("aud_scheduled_task")
public class AudScheduledTask extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 任务名称
     */
    private String taskName;

    /**
     * 任务编码
     */
    private String taskCode;

    /**
     * Cron表达式
     */
    private String cron;

    /**
     * 状态 1启用 0停用
     */
    private Integer status;

    /**
     * 上次执行时间
     */
    private LocalDateTime lastRunTime;

    /**
     * 上次执行结果
     */
    private Integer lastRunResult;

    // <gen:end key="entity-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}
