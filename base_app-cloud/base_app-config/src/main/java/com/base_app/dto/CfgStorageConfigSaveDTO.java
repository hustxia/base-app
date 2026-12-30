package com.base_app.dto;

import jakarta.validation.constraints.Size;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 存储配置保存 DTO（新增/修改）
 */
@Data
public class CfgStorageConfigSaveDTO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    // <gen:begin key="dto-fields">
    /**
     * 主键，新增时为空
     */
    private Long id;

    @Size(max = 32, message = "存储编码长度不能超过32")
    private String storageCode;
    @Size(max = 16, message = "存储类型 local/oss/s3长度不能超过16")
    private String storageType;
    @Size(max = 255, message = "访问端点长度不能超过255")
    private String endpoint;
    @Size(max = 64, message = "桶名长度不能超过64")
    private String bucket;
    private Integer status;
    // <gen:end key="dto-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}
