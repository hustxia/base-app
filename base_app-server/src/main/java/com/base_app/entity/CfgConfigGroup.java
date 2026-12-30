package com.base_app.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.base_app.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 参数分组
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("cfg_config_group")
public class CfgConfigGroup extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 分组编码
     */
    private String groupCode;

    /**
     * 分组名称
     */
    private String groupName;

    /**
     * 排序
     */
    private Integer sortNo;

    // <gen:end key="entity-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}
