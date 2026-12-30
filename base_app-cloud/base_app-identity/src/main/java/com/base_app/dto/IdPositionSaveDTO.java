package com.base_app.dto;

import jakarta.validation.constraints.Size;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 岗位主表保存 DTO（新增/修改）
 */
@Data
public class IdPositionSaveDTO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    // <gen:begin key="dto-fields">
    /**
     * 主键，新增时为空
     */
    private Long id;

    @Size(max = 64, message = "岗位名称长度不能超过64")
    private String positionName;
    @Size(max = 32, message = "岗位编码长度不能超过32")
    private String positionCode;
    private Long orgId;
    @Size(max = 16, message = "职级长度不能超过16")
    private String grade;
    private Integer status;
    // <gen:end key="dto-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}
