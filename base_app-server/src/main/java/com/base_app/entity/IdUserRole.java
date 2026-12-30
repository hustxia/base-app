package com.base_app.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.base_app.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 用户-角色关联
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("id_user_role")
public class IdUserRole extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 用户ID
     */
    private Long userId;

    /**
     * 角色ID
     */
    private Long roleId;

    /**
     * 限定组织ID
     */
    private Long orgId;

    // <gen:end key="entity-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}
