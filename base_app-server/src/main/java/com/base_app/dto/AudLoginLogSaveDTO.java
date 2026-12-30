package com.base_app.dto;

import java.time.LocalDateTime;

import jakarta.validation.constraints.Size;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 登录日志保存 DTO（新增/修改）
 */
@Data
public class AudLoginLogSaveDTO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    // <gen:begin key="dto-fields">
    /**
     * 主键，新增时为空
     */
    private Long id;

    @Size(max = 64, message = "账号长度不能超过64")
    private String username;
    @Size(max = 32, message = "登录IP长度不能超过32")
    private String loginIp;
    private LocalDateTime loginTime;
    private Integer loginType;
    private Integer success;
    @Size(max = 255, message = "失败原因长度不能超过255")
    private String failReason;
    // <gen:end key="dto-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}
