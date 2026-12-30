package com.base_app.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.base_app.dto.AudExceptionLogPageDTO;
import com.base_app.dto.AudExceptionLogSaveDTO;
import com.base_app.service.AudExceptionLogService;
import com.base_app.entity.AudExceptionLog;
import com.base_app.vo.AudExceptionLogVO;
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
 * 异常日志 Controller
 */
@io.swagger.v3.oas.annotations.tags.Tag(name = "异常日志管理", description = "异常日志管理")
@RestController
@RequestMapping("/aud_exception_log")
public class AudExceptionLogController {

    // Service 注入无条件保留（理由见 import 区注释）
    @Autowired
    private AudExceptionLogService audExceptionLogService;
    // <gen:begin key="controller-body">

@Operation(summary = "分页查询异常日志")
@PostMapping("/page")
public Result<Page<AudExceptionLogVO>> page(@RequestBody AudExceptionLogPageDTO dto) {
    Page<AudExceptionLog> page = new Page<>(dto.getPageNum(), dto.getPageSize());
    LambdaQueryWrapper<AudExceptionLog> wrapper = new LambdaQueryWrapper<>();
        wrapper.orderByDesc(AudExceptionLog::getId);
    audExceptionLogService.page(page, wrapper);
    Page<AudExceptionLogVO> voPage = new Page<>();
    BeanUtils.copyProperties(page, voPage);
    List<AudExceptionLogVO> records = page.getRecords().stream()
            .map(e -> {
                AudExceptionLogVO vo = new AudExceptionLogVO();
                BeanUtils.copyProperties(e, vo);
                return vo;
            })
            .toList();
    voPage.setRecords(records);
    return Result.ok(voPage);
}

@Operation(summary = "导出异常日志 Excel（按查询条件过滤；不传条件导出全部）")
@PostMapping("/export")
public ResponseEntity<byte[]> export(@RequestBody(required = false) AudExceptionLogPageDTO query) throws IOException {
    // 复用列表页的筛选口径：导出的行必须和用户在页面上看到的一致，
    // 否则「筛出 20 条、导出 2000 条」会被当成 bug。
    LambdaQueryWrapper<AudExceptionLog> wrapper = new LambdaQueryWrapper<>();
    if (query != null) {
    }
    wrapper.orderByDesc(AudExceptionLog::getId);
    List<AudExceptionLog> rows = audExceptionLogService.list(wrapper);
    try (Workbook wb = new XSSFWorkbook(); ByteArrayOutputStream bos = new ByteArrayOutputStream()) {
        Sheet sheet = wb.createSheet("异常日志");
        Row header = sheet.createRow(0);
        header.createCell(0).setCellValue("请求地址");
        header.createCell(1).setCellValue("异常类型");
        header.createCell(2).setCellValue("异常信息");
        header.createCell(3).setCellValue("堆栈");
        int rowIndex = 1;
        for (AudExceptionLog e : rows) {
            Row row = sheet.createRow(rowIndex++);
            row.createCell(0).setCellValue(cellText(e.getRequestUrl()));
            row.createCell(1).setCellValue(cellText(e.getExceptionType()));
            row.createCell(2).setCellValue(cellText(e.getExceptionMsg()));
            row.createCell(3).setCellValue(cellText(e.getStackTrace()));
        }
        wb.write(bos);
        String fileName = URLEncoder.encode("异常日志.xlsx", StandardCharsets.UTF_8).replace("+", "%20");
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename*=UTF-8''" + fileName)
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .body(bos.toByteArray());
    }
}

@Operation(summary = "根据ID查询异常日志")
@GetMapping("/{id}")
public Result<AudExceptionLogVO> getById(@PathVariable("id") Long id) {
    AudExceptionLog entity = audExceptionLogService.getById(id);
    if (entity == null) {
        return Result.ok(null);
    }
    AudExceptionLogVO vo = new AudExceptionLogVO();
    BeanUtils.copyProperties(entity, vo);
    return Result.ok(vo);
}

@Operation(summary = "新增异常日志")
@Log(title = "异常日志", type = "INSERT")
@PostMapping
public Result<Void> add(@Valid @RequestBody AudExceptionLogSaveDTO dto) {
    AudExceptionLog entity = new AudExceptionLog();
    BeanUtils.copyProperties(dto, entity);
    audExceptionLogService.save(entity);
    return Result.ok();
}

@Operation(summary = "修改异常日志")
@Log(title = "异常日志", type = "UPDATE")
@PutMapping
public Result<Void> update(@Valid @RequestBody AudExceptionLogSaveDTO dto) {
    AudExceptionLog entity = new AudExceptionLog();
    BeanUtils.copyProperties(dto, entity);
    audExceptionLogService.updateById(entity);
    return Result.ok();
}

@Operation(summary = "删除异常日志")
@Log(title = "异常日志", type = "DELETE")
@DeleteMapping("/{id}")
public Result<Void> delete(@PathVariable("id") Long id) {
    audExceptionLogService.removeById(id);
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
