package com.base_app.dto;

import java.time.LocalDateTime;

import jakarta.validation.constraints.Size;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 定时任务配置保存 DTO（新增/修改）
 */
@Data
public class AudScheduledTaskSaveDTO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    // <gen:begin key="dto-fields">
    /**
     * 主键，新增时为空
     */
    private Long id;

    @Size(max = 64, message = "任务名称长度不能超过64")
    private String taskName;
    @Size(max = 64, message = "任务编码长度不能超过64")
    private String taskCode;
    @Size(max = 64, message = "Cron表达式长度不能超过64")
    private String cron;
    private Integer status;
    private LocalDateTime lastRunTime;
    private Integer lastRunResult;
    // <gen:end key="dto-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}
