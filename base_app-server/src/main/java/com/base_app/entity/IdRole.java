package com.base_app.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.base_app.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 角色主表
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("id_role")
public class IdRole extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 角色名称
     */
    private String roleName;

    /**
     * 角色编码
     */
    private String roleCode;

    /**
     * 上级角色ID（继承）
     */
    private Long parentId;

    /**
     * 角色说明
     */
    private String description;

    /**
     * 状态
     */
    private Integer status;

    // <gen:end key="entity-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}
