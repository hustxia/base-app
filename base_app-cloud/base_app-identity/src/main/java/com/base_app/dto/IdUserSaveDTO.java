package com.base_app.dto;

import java.time.LocalDateTime;

import jakarta.validation.constraints.Size;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 用户主表保存 DTO（新增/修改）
 */
@Data
public class IdUserSaveDTO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    // <gen:begin key="dto-fields">
    /**
     * 主键，新增时为空
     */
    private Long id;

    @Size(max = 64, message = "登录账号长度不能超过64")
    private String username;
    @Size(max = 64, message = "姓名长度不能超过64")
    private String realName;
    @Size(max = 128, message = "密码哈希长度不能超过128")
    private String passwordHash;
    @Size(max = 20, message = "手机号长度不能超过20")
    private String mobile;
    @Size(max = 64, message = "邮箱长度不能超过64")
    private String email;
    private Integer status;
    private LocalDateTime lastLoginTime;
    // <gen:end key="dto-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}
