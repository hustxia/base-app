package com.base_app.dto;

import java.time.LocalDate;

import jakarta.validation.constraints.Size;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 用户扩展信息保存 DTO（新增/修改）
 */
@Data
public class IdUserProfileSaveDTO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    // <gen:begin key="dto-fields">
    /**
     * 主键，新增时为空
     */
    private Long id;

    private Long userId;
    @Size(max = 32, message = "工号长度不能超过32")
    private String employeeNo;
    @Size(max = 255, message = "头像地址长度不能超过255")
    private String avatar;
    private LocalDate hireDate;
    private LocalDate birthday;
    @Size(max = 255, message = "联系地址长度不能超过255")
    private String address;
    // <gen:end key="dto-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}
