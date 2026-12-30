package com.base_app.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.base_app.dto.CfgDictTypePageDTO;
import com.base_app.dto.CfgDictTypeSaveDTO;
import com.base_app.service.CfgDictTypeService;
import com.base_app.entity.CfgDictType;
import com.base_app.vo.CfgDictTypeVO;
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
 * 字典类型 Controller
 */
@io.swagger.v3.oas.annotations.tags.Tag(name = "字典类型管理", description = "字典类型管理")
@RestController
@RequestMapping("/cfg_dict_type")
public class CfgDictTypeController {

    // Service 注入无条件保留（理由见 import 区注释）
    @Autowired
    private CfgDictTypeService cfgDictTypeService;
    @Autowired
    private com.base_app.common.util.DictTexts dictTexts;
    // <gen:begin key="controller-body">

@Operation(summary = "分页查询字典类型")
@PostMapping("/page")
public Result<Page<CfgDictTypeVO>> page(@RequestBody CfgDictTypePageDTO dto) {
    Page<CfgDictType> page = new Page<>(dto.getPageNum(), dto.getPageSize());
    LambdaQueryWrapper<CfgDictType> wrapper = new LambdaQueryWrapper<>();
        wrapper.orderByDesc(CfgDictType::getId);
    cfgDictTypeService.page(page, wrapper);
    Page<CfgDictTypeVO> voPage = new Page<>();
    BeanUtils.copyProperties(page, voPage);
    List<CfgDictTypeVO> records = page.getRecords().stream()
            .map(e -> {
                CfgDictTypeVO vo = new CfgDictTypeVO();
                BeanUtils.copyProperties(e, vo);
                return vo;
            })
            .toList();
    voPage.setRecords(records);
    return Result.ok(voPage);
}

@Operation(summary = "导出字典类型 Excel（按查询条件过滤；不传条件导出全部）")
@PostMapping("/export")
public ResponseEntity<byte[]> export(@RequestBody(required = false) CfgDictTypePageDTO query) throws IOException {
    // 复用列表页的筛选口径：导出的行必须和用户在页面上看到的一致，
    // 否则「筛出 20 条、导出 2000 条」会被当成 bug。
    LambdaQueryWrapper<CfgDictType> wrapper = new LambdaQueryWrapper<>();
    if (query != null) {
    }
    wrapper.orderByDesc(CfgDictType::getId);
    List<CfgDictType> rows = cfgDictTypeService.list(wrapper);
    try (Workbook wb = new XSSFWorkbook(); ByteArrayOutputStream bos = new ByteArrayOutputStream()) {
        Sheet sheet = wb.createSheet("字典类型");
        Row header = sheet.createRow(0);
        header.createCell(0).setCellValue("字典类型编码");
        header.createCell(1).setCellValue("字典类型名称");
        header.createCell(2).setCellValue("状态");
        header.createCell(3).setCellValue("备注");
        int rowIndex = 1;
        for (CfgDictType e : rows) {
            Row row = sheet.createRow(rowIndex++);
            row.createCell(0).setCellValue(cellText(e.getDictType()));
            row.createCell(1).setCellValue(cellText(e.getDictName()));
            // 字典列导出中文标签，与页面显示一致；null 写空串，不能落成字面量 "null"
            row.createCell(2).setCellValue(e.getStatus() == null ? "" : dictTexts.label("sys_status", String.valueOf(e.getStatus())));
            row.createCell(3).setCellValue(cellText(e.getRemark()));
        }
        wb.write(bos);
        String fileName = URLEncoder.encode("字典类型.xlsx", StandardCharsets.UTF_8).replace("+", "%20");
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename*=UTF-8''" + fileName)
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .body(bos.toByteArray());
    }
}

@Operation(summary = "根据ID查询字典类型")
@GetMapping("/{id}")
public Result<CfgDictTypeVO> getById(@PathVariable("id") Long id) {
    CfgDictType entity = cfgDictTypeService.getById(id);
    if (entity == null) {
        return Result.ok(null);
    }
    CfgDictTypeVO vo = new CfgDictTypeVO();
    BeanUtils.copyProperties(entity, vo);
    return Result.ok(vo);
}

@Operation(summary = "新增字典类型")
@Log(title = "字典类型", type = "INSERT")
@PostMapping
public Result<Void> add(@Valid @RequestBody CfgDictTypeSaveDTO dto) {
    CfgDictType entity = new CfgDictType();
    BeanUtils.copyProperties(dto, entity);
    cfgDictTypeService.save(entity);
    return Result.ok();
}

@Operation(summary = "修改字典类型")
@Log(title = "字典类型", type = "UPDATE")
@PutMapping
public Result<Void> update(@Valid @RequestBody CfgDictTypeSaveDTO dto) {
    CfgDictType entity = new CfgDictType();
    BeanUtils.copyProperties(dto, entity);
    cfgDictTypeService.updateById(entity);
    return Result.ok();
}

@Operation(summary = "删除字典类型")
@Log(title = "字典类型", type = "DELETE")
@DeleteMapping("/{id}")
public Result<Void> delete(@PathVariable("id") Long id) {
    cfgDictTypeService.removeById(id);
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
