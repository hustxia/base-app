package com.base_app.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.base_app.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 岗位主表
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("id_position")
public class IdPosition extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 岗位名称
     */
    private String positionName;

    /**
     * 岗位编码
     */
    private String positionCode;

    /**
     * 所属组织ID
     */
    private Long orgId;

    /**
     * 职级
     */
    private String grade;

    /**
     * 状态
     */
    private Integer status;

    // <gen:end key="entity-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}
