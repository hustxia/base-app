package com.base_app.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.base_app.dto.CfgStorageConfigPageDTO;
import com.base_app.dto.CfgStorageConfigSaveDTO;
import com.base_app.service.CfgStorageConfigService;
import com.base_app.entity.CfgStorageConfig;
import com.base_app.vo.CfgStorageConfigVO;
import com.base_app.common.result.Result;
import com.base_app.common.log.Log;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.ArrayList;
import java.util.List;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.math.BigDecimal;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * 存储配置 Controller
 */
@io.swagger.v3.oas.annotations.tags.Tag(name = "存储配置管理", description = "存储配置管理")
@RestController
@RequestMapping("/cfg_storage_config")
public class CfgStorageConfigController {

    // Service 注入无条件保留（理由见 import 区注释）
    @Autowired
    private CfgStorageConfigService cfgStorageConfigService;
    @Autowired
    private com.base_app.common.util.DictTexts dictTexts;
    // <gen:begin key="controller-body">

@Operation(summary = "分页查询存储配置")
@PostMapping("/page")
public Result<Page<CfgStorageConfigVO>> page(@RequestBody CfgStorageConfigPageDTO dto) {
    Page<CfgStorageConfig> page = new Page<>(dto.getPageNum(), dto.getPageSize());
    LambdaQueryWrapper<CfgStorageConfig> wrapper = new LambdaQueryWrapper<>();
        wrapper.orderByDesc(CfgStorageConfig::getId);
    cfgStorageConfigService.page(page, wrapper);
    Page<CfgStorageConfigVO> voPage = new Page<>();
    BeanUtils.copyProperties(page, voPage);
    List<CfgStorageConfigVO> records = page.getRecords().stream()
            .map(e -> {
                CfgStorageConfigVO vo = new CfgStorageConfigVO();
                BeanUtils.copyProperties(e, vo);
                return vo;
            })
            .toList();
    voPage.setRecords(records);
    return Result.ok(voPage);
}

@Operation(summary = "导出存储配置 Excel（按查询条件过滤；不传条件导出全部）")
@PostMapping("/export")
public ResponseEntity<byte[]> export(@RequestBody(required = false) CfgStorageConfigPageDTO query) throws IOException {
    // 复用列表页的筛选口径：导出的行必须和用户在页面上看到的一致，
    // 否则「筛出 20 条、导出 2000 条」会被当成 bug。
    LambdaQueryWrapper<CfgStorageConfig> wrapper = new LambdaQueryWrapper<>();
    if (query != null) {
    }
    wrapper.orderByDesc(CfgStorageConfig::getId);
    List<CfgStorageConfig> rows = cfgStorageConfigService.list(wrapper);
    try (Workbook wb = new XSSFWorkbook(); ByteArrayOutputStream bos = new ByteArrayOutputStream()) {
        Sheet sheet = wb.createSheet("存储配置");
        Row header = sheet.createRow(0);
        header.createCell(0).setCellValue("存储编码");
        header.createCell(1).setCellValue("存储类型 local/oss/s3");
        header.createCell(2).setCellValue("访问端点");
        header.createCell(3).setCellValue("桶名");
        header.createCell(4).setCellValue("状态");
        int rowIndex = 1;
        for (CfgStorageConfig e : rows) {
            Row row = sheet.createRow(rowIndex++);
            row.createCell(0).setCellValue(cellText(e.getStorageCode()));
            row.createCell(1).setCellValue(cellText(e.getStorageType()));
            row.createCell(2).setCellValue(cellText(e.getEndpoint()));
            row.createCell(3).setCellValue(cellText(e.getBucket()));
            // 字典列导出中文标签，与页面显示一致；null 写空串，不能落成字面量 "null"
            row.createCell(4).setCellValue(e.getStatus() == null ? "" : dictTexts.label("sys_status", String.valueOf(e.getStatus())));
        }
        wb.write(bos);
        String fileName = URLEncoder.encode("存储配置.xlsx", StandardCharsets.UTF_8).replace("+", "%20");
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename*=UTF-8''" + fileName)
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .body(bos.toByteArray());
    }
}

@Operation(summary = "根据ID查询存储配置")
@GetMapping("/{id}")
public Result<CfgStorageConfigVO> getById(@PathVariable("id") Long id) {
    CfgStorageConfig entity = cfgStorageConfigService.getById(id);
    if (entity == null) {
        return Result.ok(null);
    }
    CfgStorageConfigVO vo = new CfgStorageConfigVO();
    BeanUtils.copyProperties(entity, vo);
    return Result.ok(vo);
}

@Operation(summary = "新增存储配置")
@Log(title = "存储配置", type = "INSERT")
@PostMapping
public Result<Void> add(@Valid @RequestBody CfgStorageConfigSaveDTO dto) {
    CfgStorageConfig entity = new CfgStorageConfig();
    BeanUtils.copyProperties(dto, entity);
    cfgStorageConfigService.save(entity);
    return Result.ok();
}

@Operation(summary = "修改存储配置")
@Log(title = "存储配置", type = "UPDATE")
@PutMapping
public Result<Void> update(@Valid @RequestBody CfgStorageConfigSaveDTO dto) {
    CfgStorageConfig entity = new CfgStorageConfig();
    BeanUtils.copyProperties(dto, entity);
    cfgStorageConfigService.updateById(entity);
    return Result.ok();
}

@Operation(summary = "删除存储配置")
@Log(title = "存储配置", type = "DELETE")
@DeleteMapping("/{id}")
public Result<Void> delete(@PathVariable("id") Long id) {
    cfgStorageConfigService.removeById(id);
    return Result.ok();
}
    // <gen:end key="controller-body">

    private static String cellText(Object value) {
        return value == null ? "" : String.valueOf(value);
    }

    private static double cellNum(Object value) {
        return value instanceof Number number ? number.doubleValue() : 0D;
    }

    private static String text(Row row, Integer col) {
        if (col == null || row == null) {
            return null;
        }
        String value = cellText(row.getCell(col)).trim();
        return value.isEmpty() ? null : value;
    }
    // ===== 以下为手写区：自定义接口写在这里，重新生成不会被覆盖 =====
}
