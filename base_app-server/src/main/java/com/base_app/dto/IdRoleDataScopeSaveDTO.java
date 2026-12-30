package com.base_app.dto;

import jakarta.validation.constraints.Size;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 角色数据范围规则保存 DTO（新增/修改）
 */
@Data
public class IdRoleDataScopeSaveDTO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    // <gen:begin key="dto-fields">
    /**
     * 主键，新增时为空
     */
    private Long id;

    private Long roleId;
    private Integer scopeType;
    @Size(max = 64, message = "资源标识长度不能超过64")
    private String resourceCode;
    private String customSql;
    // <gen:end key="dto-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}
