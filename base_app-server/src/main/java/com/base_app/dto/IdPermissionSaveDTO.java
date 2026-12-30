package com.base_app.dto;

import jakarta.validation.constraints.Size;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 权限项保存 DTO（新增/修改）
 */
@Data
public class IdPermissionSaveDTO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    // <gen:begin key="dto-fields">
    /**
     * 主键，新增时为空
     */
    private Long id;

    @Size(max = 64, message = "权限名称长度不能超过64")
    private String permName;
    @Size(max = 64, message = "权限标识长度不能超过64")
    private String permCode;
    private Integer permType;
    @Size(max = 255, message = "路由或接口路径长度不能超过255")
    private String path;
    private Long parentId;
    private Integer sortNo;
    private Integer visible;
    // <gen:end key="dto-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}
