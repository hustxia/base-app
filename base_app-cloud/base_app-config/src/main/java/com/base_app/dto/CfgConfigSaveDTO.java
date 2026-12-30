package com.base_app.dto;

import jakarta.validation.constraints.Size;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 系统参数保存 DTO（新增/修改）
 */
@Data
public class CfgConfigSaveDTO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    // <gen:begin key="dto-fields">
    /**
     * 主键，新增时为空
     */
    private Long id;

    @Size(max = 64, message = "参数键长度不能超过64")
    private String configKey;
    @Size(max = 255, message = "参数值长度不能超过255")
    private String configValue;
    @Size(max = 64, message = "参数分组长度不能超过64")
    private String configGroup;
    private Integer valueType;
    private Integer encrypted;
    private Integer status;
    // <gen:end key="dto-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}
