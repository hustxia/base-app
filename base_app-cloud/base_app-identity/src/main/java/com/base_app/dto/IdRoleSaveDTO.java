package com.base_app.dto;

import jakarta.validation.constraints.Size;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 角色主表保存 DTO（新增/修改）
 */
@Data
public class IdRoleSaveDTO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    // <gen:begin key="dto-fields">
    /**
     * 主键，新增时为空
     */
    private Long id;

    @Size(max = 64, message = "角色名称长度不能超过64")
    private String roleName;
    @Size(max = 32, message = "角色编码长度不能超过32")
    private String roleCode;
    private Long parentId;
    @Size(max = 255, message = "角色说明长度不能超过255")
    private String description;
    private Integer status;
    // <gen:end key="dto-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}
