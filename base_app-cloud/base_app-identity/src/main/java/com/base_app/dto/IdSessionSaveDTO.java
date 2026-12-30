package com.base_app.dto;

import java.time.LocalDateTime;

import jakarta.validation.constraints.Size;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 在线会话（令牌落库）保存 DTO（新增/修改）
 */
@Data
public class IdSessionSaveDTO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    // <gen:begin key="dto-fields">
    /**
     * 主键，新增时为空
     */
    private Long id;

    @Size(max = 128, message = "访问令牌长度不能超过128")
    private String token;
    private Long userId;
    @Size(max = 64, message = "账号长度不能超过64")
    private String username;
    @Size(max = 16, message = "用户类型长度不能超过16")
    private String userType;
    private LocalDateTime expireAt;
    // <gen:end key="dto-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}
