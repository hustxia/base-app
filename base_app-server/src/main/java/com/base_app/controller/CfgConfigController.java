package com.base_app.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.base_app.dto.CfgConfigPageDTO;
import com.base_app.dto.CfgConfigSaveDTO;
import com.base_app.service.CfgConfigService;
import com.base_app.entity.CfgConfig;
import com.base_app.vo.CfgConfigVO;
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
 * 系统参数 Controller
 */
@io.swagger.v3.oas.annotations.tags.Tag(name = "系统参数管理", description = "系统参数管理")
@RestController
@RequestMapping("/cfg_config")
public class CfgConfigController {

    // Service 注入无条件保留（理由见 import 区注释）
    @Autowired
    private CfgConfigService cfgConfigService;
    @Autowired
    private com.base_app.common.util.DictTexts dictTexts;
    // <gen:begin key="controller-body">

@Operation(summary = "分页查询系统参数")
@PostMapping("/page")
public Result<Page<CfgConfigVO>> page(@RequestBody CfgConfigPageDTO dto) {
    Page<CfgConfig> page = new Page<>(dto.getPageNum(), dto.getPageSize());
    LambdaQueryWrapper<CfgConfig> wrapper = new LambdaQueryWrapper<>();
        wrapper.orderByDesc(CfgConfig::getId);
    cfgConfigService.page(page, wrapper);
    Page<CfgConfigVO> voPage = new Page<>();
    BeanUtils.copyProperties(page, voPage);
    List<CfgConfigVO> records = page.getRecords().stream()
            .map(e -> {
                CfgConfigVO vo = new CfgConfigVO();
                BeanUtils.copyProperties(e, vo);
                return vo;
            })
            .toList();
    voPage.setRecords(records);
    return Result.ok(voPage);
}

@Operation(summary = "导出系统参数 Excel（按查询条件过滤；不传条件导出全部）")
@PostMapping("/export")
public ResponseEntity<byte[]> export(@RequestBody(required = false) CfgConfigPageDTO query) throws IOException {
    // 复用列表页的筛选口径：导出的行必须和用户在页面上看到的一致，
    // 否则「筛出 20 条、导出 2000 条」会被当成 bug。
    LambdaQueryWrapper<CfgConfig> wrapper = new LambdaQueryWrapper<>();
    if (query != null) {
    }
    wrapper.orderByDesc(CfgConfig::getId);
    List<CfgConfig> rows = cfgConfigService.list(wrapper);
    try (Workbook wb = new XSSFWorkbook(); ByteArrayOutputStream bos = new ByteArrayOutputStream()) {
        Sheet sheet = wb.createSheet("系统参数");
        Row header = sheet.createRow(0);
        header.createCell(0).setCellValue("参数键");
        header.createCell(1).setCellValue("参数值");
        header.createCell(2).setCellValue("参数分组");
        header.createCell(3).setCellValue("值类型 1字符串 2数字 3布尔");
        header.createCell(4).setCellValue("是否加密");
        header.createCell(5).setCellValue("状态");
        int rowIndex = 1;
        for (CfgConfig e : rows) {
            Row row = sheet.createRow(rowIndex++);
            row.createCell(0).setCellValue(cellText(e.getConfigKey()));
            row.createCell(1).setCellValue(cellText(e.getConfigValue()));
            row.createCell(2).setCellValue(cellText(e.getConfigGroup()));
            row.createCell(3).setCellValue(cellNum(e.getValueType()));
            row.createCell(4).setCellValue(cellNum(e.getEncrypted()));
            // 字典列导出中文标签，与页面显示一致；null 写空串，不能落成字面量 "null"
            row.createCell(5).setCellValue(e.getStatus() == null ? "" : dictTexts.label("sys_status", String.valueOf(e.getStatus())));
        }
        wb.write(bos);
        String fileName = URLEncoder.encode("系统参数.xlsx", StandardCharsets.UTF_8).replace("+", "%20");
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename*=UTF-8''" + fileName)
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .body(bos.toByteArray());
    }
}

@Operation(summary = "根据ID查询系统参数")
@GetMapping("/{id}")
public Result<CfgConfigVO> getById(@PathVariable("id") Long id) {
    CfgConfig entity = cfgConfigService.getById(id);
    if (entity == null) {
        return Result.ok(null);
    }
    CfgConfigVO vo = new CfgConfigVO();
    BeanUtils.copyProperties(entity, vo);
    return Result.ok(vo);
}

@Operation(summary = "新增系统参数")
@Log(title = "系统参数", type = "INSERT")
@PostMapping
public Result<Void> add(@Valid @RequestBody CfgConfigSaveDTO dto) {
    CfgConfig entity = new CfgConfig();
    BeanUtils.copyProperties(dto, entity);
    cfgConfigService.save(entity);
    return Result.ok();
}

@Operation(summary = "修改系统参数")
@Log(title = "系统参数", type = "UPDATE")
@PutMapping
public Result<Void> update(@Valid @RequestBody CfgConfigSaveDTO dto) {
    CfgConfig entity = new CfgConfig();
    BeanUtils.copyProperties(dto, entity);
    cfgConfigService.updateById(entity);
    return Result.ok();
}

@Operation(summary = "删除系统参数")
@Log(title = "系统参数", type = "DELETE")
@DeleteMapping("/{id}")
public Result<Void> delete(@PathVariable("id") Long id) {
    cfgConfigService.removeById(id);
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
