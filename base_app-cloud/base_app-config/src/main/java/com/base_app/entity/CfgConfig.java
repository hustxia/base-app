package com.base_app.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.base_app.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 系统参数
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("cfg_config")
public class CfgConfig extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 参数键
     */
    private String configKey;

    /**
     * 参数值
     */
    private String configValue;

    /**
     * 参数分组
     */
    private String configGroup;

    /**
     * 值类型 1字符串 2数字 3布尔
     */
    private Integer valueType;

    /**
     * 是否加密
     */
    private Integer encrypted;

    /**
     * 状态
     */
    private Integer status;

    // <gen:end key="entity-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}
