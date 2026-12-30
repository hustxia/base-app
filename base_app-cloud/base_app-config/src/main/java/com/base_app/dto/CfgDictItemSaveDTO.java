package com.base_app.dto;

import jakarta.validation.constraints.Size;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 字典项保存 DTO（新增/修改）
 */
@Data
public class CfgDictItemSaveDTO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    // <gen:begin key="dto-fields">
    /**
     * 主键，新增时为空
     */
    private Long id;

    @Size(max = 64, message = "字典类型编码长度不能超过64")
    private String dictType;
    @Size(max = 64, message = "显示标签长度不能超过64")
    private String itemLabel;
    @Size(max = 64, message = "存储值长度不能超过64")
    private String itemValue;
    private Integer sortNo;
    private Integer status;
    // <gen:end key="dto-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}
