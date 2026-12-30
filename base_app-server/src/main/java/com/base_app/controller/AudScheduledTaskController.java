package com.base_app.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.base_app.dto.AudScheduledTaskPageDTO;
import com.base_app.dto.AudScheduledTaskSaveDTO;
import com.base_app.service.AudScheduledTaskService;
import com.base_app.entity.AudScheduledTask;
import com.base_app.vo.AudScheduledTaskVO;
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
 * 定时任务配置 Controller
 */
@io.swagger.v3.oas.annotations.tags.Tag(name = "定时任务配置管理", description = "定时任务配置管理")
@RestController
@RequestMapping("/aud_scheduled_task")
public class AudScheduledTaskController {

    // Service 注入无条件保留（理由见 import 区注释）
    @Autowired
    private AudScheduledTaskService audScheduledTaskService;
    @Autowired
    private com.base_app.common.util.DictTexts dictTexts;
    // <gen:begin key="controller-body">

@Operation(summary = "分页查询定时任务配置")
@PostMapping("/page")
public Result<Page<AudScheduledTaskVO>> page(@RequestBody AudScheduledTaskPageDTO dto) {
    Page<AudScheduledTask> page = new Page<>(dto.getPageNum(), dto.getPageSize());
    LambdaQueryWrapper<AudScheduledTask> wrapper = new LambdaQueryWrapper<>();
        wrapper.orderByDesc(AudScheduledTask::getId);
    audScheduledTaskService.page(page, wrapper);
    Page<AudScheduledTaskVO> voPage = new Page<>();
    BeanUtils.copyProperties(page, voPage);
    List<AudScheduledTaskVO> records = page.getRecords().stream()
            .map(e -> {
                AudScheduledTaskVO vo = new AudScheduledTaskVO();
                BeanUtils.copyProperties(e, vo);
                return vo;
            })
            .toList();
    voPage.setRecords(records);
    return Result.ok(voPage);
}

@Operation(summary = "导出定时任务配置 Excel（按查询条件过滤；不传条件导出全部）")
@PostMapping("/export")
public ResponseEntity<byte[]> export(@RequestBody(required = false) AudScheduledTaskPageDTO query) throws IOException {
    // 复用列表页的筛选口径：导出的行必须和用户在页面上看到的一致，
    // 否则「筛出 20 条、导出 2000 条」会被当成 bug。
    LambdaQueryWrapper<AudScheduledTask> wrapper = new LambdaQueryWrapper<>();
    if (query != null) {
    }
    wrapper.orderByDesc(AudScheduledTask::getId);
    List<AudScheduledTask> rows = audScheduledTaskService.list(wrapper);
    try (Workbook wb = new XSSFWorkbook(); ByteArrayOutputStream bos = new ByteArrayOutputStream()) {
        Sheet sheet = wb.createSheet("定时任务配置");
        Row header = sheet.createRow(0);
        header.createCell(0).setCellValue("任务名称");
        header.createCell(1).setCellValue("任务编码");
        header.createCell(2).setCellValue("Cron表达式");
        header.createCell(3).setCellValue("状态 1启用 0停用");
        header.createCell(4).setCellValue("上次执行时间");
        header.createCell(5).setCellValue("上次执行结果");
        int rowIndex = 1;
        for (AudScheduledTask e : rows) {
            Row row = sheet.createRow(rowIndex++);
            row.createCell(0).setCellValue(cellText(e.getTaskName()));
            row.createCell(1).setCellValue(cellText(e.getTaskCode()));
            row.createCell(2).setCellValue(cellText(e.getCron()));
            row.createCell(3).setCellValue(cellNum(e.getStatus()));
            row.createCell(4).setCellValue(cellText(e.getLastRunTime()));
            row.createCell(5).setCellValue(cellNum(e.getLastRunResult()));
        }
        wb.write(bos);
        String fileName = URLEncoder.encode("定时任务配置.xlsx", StandardCharsets.UTF_8).replace("+", "%20");
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename*=UTF-8''" + fileName)
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .body(bos.toByteArray());
    }
}

@Operation(summary = "根据ID查询定时任务配置")
@GetMapping("/{id}")
public Result<AudScheduledTaskVO> getById(@PathVariable("id") Long id) {
    AudScheduledTask entity = audScheduledTaskService.getById(id);
    if (entity == null) {
        return Result.ok(null);
    }
    AudScheduledTaskVO vo = new AudScheduledTaskVO();
    BeanUtils.copyProperties(entity, vo);
    return Result.ok(vo);
}

@Operation(summary = "新增定时任务配置")
@Log(title = "定时任务配置", type = "INSERT")
@PostMapping
public Result<Void> add(@Valid @RequestBody AudScheduledTaskSaveDTO dto) {
    AudScheduledTask entity = new AudScheduledTask();
    BeanUtils.copyProperties(dto, entity);
    audScheduledTaskService.save(entity);
    return Result.ok();
}

@Operation(summary = "修改定时任务配置")
@Log(title = "定时任务配置", type = "UPDATE")
@PutMapping
public Result<Void> update(@Valid @RequestBody AudScheduledTaskSaveDTO dto) {
    AudScheduledTask entity = new AudScheduledTask();
    BeanUtils.copyProperties(dto, entity);
    audScheduledTaskService.updateById(entity);
    return Result.ok();
}

@Operation(summary = "删除定时任务配置")
@Log(title = "定时任务配置", type = "DELETE")
@DeleteMapping("/{id}")
public Result<Void> delete(@PathVariable("id") Long id) {
    audScheduledTaskService.removeById(id);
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
