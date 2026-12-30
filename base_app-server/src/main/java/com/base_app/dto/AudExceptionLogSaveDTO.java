package com.base_app.dto;

import jakarta.validation.constraints.Size;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 异常日志保存 DTO（新增/修改）
 */
@Data
public class AudExceptionLogSaveDTO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    // <gen:begin key="dto-fields">
    /**
     * 主键，新增时为空
     */
    private Long id;

    @Size(max = 255, message = "请求地址长度不能超过255")
    private String requestUrl;
    @Size(max = 128, message = "异常类型长度不能超过128")
    private String exceptionType;
    private String exceptionMsg;
    private String stackTrace;
    // <gen:end key="dto-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}
