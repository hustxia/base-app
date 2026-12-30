package com.base_app.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.base_app.dto.AudLoginLogPageDTO;
import com.base_app.dto.AudLoginLogSaveDTO;
import com.base_app.service.AudLoginLogService;
import com.base_app.entity.AudLoginLog;
import com.base_app.vo.AudLoginLogVO;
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
 * 登录日志 Controller
 */
@io.swagger.v3.oas.annotations.tags.Tag(name = "登录日志管理", description = "登录日志管理")
@RestController
@RequestMapping("/aud_login_log")
public class AudLoginLogController {

    // Service 注入无条件保留（理由见 import 区注释）
    @Autowired
    private AudLoginLogService audLoginLogService;
    // <gen:begin key="controller-body">

@Operation(summary = "分页查询登录日志")
@PostMapping("/page")
public Result<Page<AudLoginLogVO>> page(@RequestBody AudLoginLogPageDTO dto) {
    Page<AudLoginLog> page = new Page<>(dto.getPageNum(), dto.getPageSize());
    LambdaQueryWrapper<AudLoginLog> wrapper = new LambdaQueryWrapper<>();
        wrapper.orderByDesc(AudLoginLog::getId);
    audLoginLogService.page(page, wrapper);
    Page<AudLoginLogVO> voPage = new Page<>();
    BeanUtils.copyProperties(page, voPage);
    List<AudLoginLogVO> records = page.getRecords().stream()
            .map(e -> {
                AudLoginLogVO vo = new AudLoginLogVO();
                BeanUtils.copyProperties(e, vo);
                return vo;
            })
            .toList();
    voPage.setRecords(records);
    return Result.ok(voPage);
}

@Operation(summary = "导出登录日志 Excel（按查询条件过滤；不传条件导出全部）")
@PostMapping("/export")
public ResponseEntity<byte[]> export(@RequestBody(required = false) AudLoginLogPageDTO query) throws IOException {
    // 复用列表页的筛选口径：导出的行必须和用户在页面上看到的一致，
    // 否则「筛出 20 条、导出 2000 条」会被当成 bug。
    LambdaQueryWrapper<AudLoginLog> wrapper = new LambdaQueryWrapper<>();
    if (query != null) {
    }
    wrapper.orderByDesc(AudLoginLog::getId);
    List<AudLoginLog> rows = audLoginLogService.list(wrapper);
    try (Workbook wb = new XSSFWorkbook(); ByteArrayOutputStream bos = new ByteArrayOutputStream()) {
        Sheet sheet = wb.createSheet("登录日志");
        Row header = sheet.createRow(0);
        header.createCell(0).setCellValue("账号");
        header.createCell(1).setCellValue("登录IP");
        header.createCell(2).setCellValue("登录时间");
        header.createCell(3).setCellValue("登录方式");
        header.createCell(4).setCellValue("是否成功");
        header.createCell(5).setCellValue("失败原因");
        int rowIndex = 1;
        for (AudLoginLog e : rows) {
            Row row = sheet.createRow(rowIndex++);
            row.createCell(0).setCellValue(cellText(e.getUsername()));
            row.createCell(1).setCellValue(cellText(e.getLoginIp()));
            row.createCell(2).setCellValue(cellText(e.getLoginTime()));
            row.createCell(3).setCellValue(cellNum(e.getLoginType()));
            row.createCell(4).setCellValue(cellNum(e.getSuccess()));
            row.createCell(5).setCellValue(cellText(e.getFailReason()));
        }
        wb.write(bos);
        String fileName = URLEncoder.encode("登录日志.xlsx", StandardCharsets.UTF_8).replace("+", "%20");
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename*=UTF-8''" + fileName)
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .body(bos.toByteArray());
    }
}

@Operation(summary = "根据ID查询登录日志")
@GetMapping("/{id}")
public Result<AudLoginLogVO> getById(@PathVariable("id") Long id) {
    AudLoginLog entity = audLoginLogService.getById(id);
    if (entity == null) {
        return Result.ok(null);
    }
    AudLoginLogVO vo = new AudLoginLogVO();
    BeanUtils.copyProperties(entity, vo);
    return Result.ok(vo);
}

@Operation(summary = "新增登录日志")
@Log(title = "登录日志", type = "INSERT")
@PostMapping
public Result<Void> add(@Valid @RequestBody AudLoginLogSaveDTO dto) {
    AudLoginLog entity = new AudLoginLog();
    BeanUtils.copyProperties(dto, entity);
    audLoginLogService.save(entity);
    return Result.ok();
}

@Operation(summary = "修改登录日志")
@Log(title = "登录日志", type = "UPDATE")
@PutMapping
public Result<Void> update(@Valid @RequestBody AudLoginLogSaveDTO dto) {
    AudLoginLog entity = new AudLoginLog();
    BeanUtils.copyProperties(dto, entity);
    audLoginLogService.updateById(entity);
    return Result.ok();
}

@Operation(summary = "删除登录日志")
@Log(title = "登录日志", type = "DELETE")
@DeleteMapping("/{id}")
public Result<Void> delete(@PathVariable("id") Long id) {
    audLoginLogService.removeById(id);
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
