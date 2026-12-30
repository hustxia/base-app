package com.base_app.dto;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 用户-组织关联保存 DTO（新增/修改）
 */
@Data
public class IdUserOrgSaveDTO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    // <gen:begin key="dto-fields">
    /**
     * 主键，新增时为空
     */
    private Long id;

    private Long userId;
    private Long orgId;
    private Integer isPrimary;
    // <gen:end key="dto-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}
