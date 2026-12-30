package com.base_app.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.base_app.dto.IdPermissionPageDTO;
import com.base_app.dto.IdPermissionSaveDTO;
import com.base_app.service.IdPermissionService;
import com.base_app.entity.IdPermission;
import com.base_app.vo.IdPermissionVO;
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
 * 权限项 Controller
 */
@io.swagger.v3.oas.annotations.tags.Tag(name = "权限项管理", description = "权限项管理")
@RestController
@RequestMapping("/id_permission")
public class IdPermissionController {

    // Service 注入无条件保留（理由见 import 区注释）
    @Autowired
    private IdPermissionService idPermissionService;
    // <gen:begin key="controller-body">

@Operation(summary = "分页查询权限项")
@PostMapping("/page")
public Result<Page<IdPermissionVO>> page(@RequestBody IdPermissionPageDTO dto) {
    Page<IdPermission> page = new Page<>(dto.getPageNum(), dto.getPageSize());
    LambdaQueryWrapper<IdPermission> wrapper = new LambdaQueryWrapper<>();
        wrapper.orderByDesc(IdPermission::getId);
    idPermissionService.page(page, wrapper);
    Page<IdPermissionVO> voPage = new Page<>();
    BeanUtils.copyProperties(page, voPage);
    List<IdPermissionVO> records = page.getRecords().stream()
            .map(e -> {
                IdPermissionVO vo = new IdPermissionVO();
                BeanUtils.copyProperties(e, vo);
                return vo;
            })
            .toList();
    voPage.setRecords(records);
    return Result.ok(voPage);
}

@Operation(summary = "导出权限项 Excel（按查询条件过滤；不传条件导出全部）")
@PostMapping("/export")
public ResponseEntity<byte[]> export(@RequestBody(required = false) IdPermissionPageDTO query) throws IOException {
    // 复用列表页的筛选口径：导出的行必须和用户在页面上看到的一致，
    // 否则「筛出 20 条、导出 2000 条」会被当成 bug。
    LambdaQueryWrapper<IdPermission> wrapper = new LambdaQueryWrapper<>();
    if (query != null) {
    }
    wrapper.orderByDesc(IdPermission::getId);
    List<IdPermission> rows = idPermissionService.list(wrapper);
    try (Workbook wb = new XSSFWorkbook(); ByteArrayOutputStream bos = new ByteArrayOutputStream()) {
        Sheet sheet = wb.createSheet("权限项");
        Row header = sheet.createRow(0);
        header.createCell(0).setCellValue("权限名称");
        header.createCell(1).setCellValue("权限标识");
        header.createCell(2).setCellValue("类型 1菜单 2按钮 3接口");
        header.createCell(3).setCellValue("路由或接口路径");
        header.createCell(4).setCellValue("上级权限");
        header.createCell(5).setCellValue("排序");
        header.createCell(6).setCellValue("是否显示");
        int rowIndex = 1;
        for (IdPermission e : rows) {
            Row row = sheet.createRow(rowIndex++);
            row.createCell(0).setCellValue(cellText(e.getPermName()));
            row.createCell(1).setCellValue(cellText(e.getPermCode()));
            row.createCell(2).setCellValue(cellNum(e.getPermType()));
            row.createCell(3).setCellValue(cellText(e.getPath()));
            row.createCell(4).setCellValue(cellNum(e.getParentId()));
            row.createCell(5).setCellValue(cellNum(e.getSortNo()));
            row.createCell(6).setCellValue(cellNum(e.getVisible()));
        }
        wb.write(bos);
        String fileName = URLEncoder.encode("权限项.xlsx", StandardCharsets.UTF_8).replace("+", "%20");
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename*=UTF-8''" + fileName)
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .body(bos.toByteArray());
    }
}

@Operation(summary = "根据ID查询权限项")
@GetMapping("/{id}")
public Result<IdPermissionVO> getById(@PathVariable("id") Long id) {
    IdPermission entity = idPermissionService.getById(id);
    if (entity == null) {
        return Result.ok(null);
    }
    IdPermissionVO vo = new IdPermissionVO();
    BeanUtils.copyProperties(entity, vo);
    return Result.ok(vo);
}

@Operation(summary = "新增权限项")
@Log(title = "权限项", type = "INSERT")
@PostMapping
public Result<Void> add(@Valid @RequestBody IdPermissionSaveDTO dto) {
    IdPermission entity = new IdPermission();
    BeanUtils.copyProperties(dto, entity);
    idPermissionService.save(entity);
    return Result.ok();
}

@Operation(summary = "修改权限项")
@Log(title = "权限项", type = "UPDATE")
@PutMapping
public Result<Void> update(@Valid @RequestBody IdPermissionSaveDTO dto) {
    IdPermission entity = new IdPermission();
    BeanUtils.copyProperties(dto, entity);
    idPermissionService.updateById(entity);
    return Result.ok();
}

@Operation(summary = "删除权限项")
@Log(title = "权限项", type = "DELETE")
@DeleteMapping("/{id}")
public Result<Void> delete(@PathVariable("id") Long id) {
    idPermissionService.removeById(id);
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
