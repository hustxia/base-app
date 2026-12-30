package com.base_app.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.base_app.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 字典项
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("cfg_dict_item")
public class CfgDictItem extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 字典类型编码
     */
    private String dictType;

    /**
     * 显示标签
     */
    private String itemLabel;

    /**
     * 存储值
     */
    private String itemValue;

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
