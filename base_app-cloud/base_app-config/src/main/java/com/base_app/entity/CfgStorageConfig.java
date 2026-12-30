package com.base_app.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.base_app.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 存储配置
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("cfg_storage_config")
public class CfgStorageConfig extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 存储编码
     */
    private String storageCode;

    /**
     * 存储类型 local/oss/s3
     */
    private String storageType;

    /**
     * 访问端点
     */
    private String endpoint;

    /**
     * 桶名
     */
    private String bucket;

    /**
     * 状态
     */
    private Integer status;

    // <gen:end key="entity-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}
