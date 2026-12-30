package com.base_app.dto;

import jakarta.validation.constraints.Size;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 文件与附件保存 DTO（新增/修改）
 */
@Data
public class CfgFileSaveDTO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    // <gen:begin key="dto-fields">
    /**
     * 主键，新增时为空
     */
    private Long id;

    @Size(max = 128, message = "原始文件名长度不能超过128")
    private String fileName;
    @Size(max = 255, message = "存储路径长度不能超过255")
    private String filePath;
    private Long fileSize;
    @Size(max = 32, message = "文件类型长度不能超过32")
    private String fileType;
    @Size(max = 32, message = "业务类型长度不能超过32")
    private String bizType;
    private Long bizId;
    private Integer versionNo;
    private Integer status;
    // <gen:end key="dto-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}
