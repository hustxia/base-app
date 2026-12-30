package com.base_app.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.base_app.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 角色数据范围规则
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("id_role_data_scope")
public class IdRoleDataScope extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 角色ID
     */
    private Long roleId;

    /**
     * 范围 1全部 2本部门 3本部门及下级 4本人 5自定义
     */
    private Integer scopeType;

    /**
     * 资源标识
     */
    private String resourceCode;

    /**
     * 自定义范围SQL
     */
    private String customSql;

    // <gen:end key="entity-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}
