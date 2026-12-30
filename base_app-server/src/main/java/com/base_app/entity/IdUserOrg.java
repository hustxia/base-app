package com.base_app.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.base_app.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 用户-组织关联
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("id_user_org")
public class IdUserOrg extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 用户ID
     */
    private Long userId;

    /**
     * 组织ID
     */
    private Long orgId;

    /**
     * 是否主组织
     */
    private Integer isPrimary;

    // <gen:end key="entity-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}
