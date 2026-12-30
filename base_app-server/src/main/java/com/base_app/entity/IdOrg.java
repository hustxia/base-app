package com.base_app.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.base_app.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 组织架构
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("id_org")
public class IdOrg extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 组织名称
     */
    private String orgName;

    /**
     * 组织编码
     */
    private String orgCode;

    /**
     * 上级组织ID
     */
    private Long parentId;

    /**
     * 类型 1公司 2部门 3班组
     */
    private Integer orgType;

    /**
     * 负责人用户ID
     */
    private Long leaderId;

    /**
     * 排序
     */
    private Integer sortNo;

    /**
     * 状态
     */
    private Integer status;

    // <gen:end key="entity-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}
