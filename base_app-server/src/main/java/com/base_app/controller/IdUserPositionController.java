package com.base_app.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.base_app.dto.IdUserPositionPageDTO;
import com.base_app.dto.IdUserPositionSaveDTO;
import com.base_app.service.IdUserPositionService;
import com.base_app.entity.IdUserPosition;
import com.base_app.vo.IdUserPositionVO;
import com.base_app.common.result.Result;
import com.base_app.common.exception.BusinessException;
import com.base_app.common.log.Log;
import org.springframework.jdbc.core.JdbcTemplate;
import io.swagger.v3.oas.annotations.Operation;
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
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import java.util.ArrayList;
import java.util.List;
import java.util.LinkedHashMap;
import java.util.Map;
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
 * 用户-岗位关联 Controller
 */
@io.swagger.v3.oas.annotations.tags.Tag(name = "用户-岗位关联管理", description = "用户-岗位关联管理")
@RestController
@RequestMapping("/id_user_position")
public class IdUserPositionController {

    // Service 注入无条件保留（理由见 import 区注释）
    @Autowired
    private IdUserPositionService idUserPositionService;
    // <gen:begin key="controller-body">
    @Autowired
    private JdbcTemplate jdbcTemplate;

@Operation(summary = "分页查询用户-岗位关联")
@PostMapping("/page")
public Result<Page<IdUserPositionVO>> page(@RequestBody IdUserPositionPageDTO dto) {
    Page<IdUserPosition> page = new Page<>(dto.getPageNum(), dto.getPageSize());
    LambdaQueryWrapper<IdUserPosition> wrapper = new LambdaQueryWrapper<>();
        wrapper.orderByDesc(IdUserPosition::getId);
    idUserPositionService.page(page, wrapper);
    Page<IdUserPositionVO> voPage = new Page<>();
    BeanUtils.copyProperties(page, voPage);
    List<IdUserPositionVO> records = page.getRecords().stream()
            .map(e -> {
                IdUserPositionVO vo = new IdUserPositionVO();
                BeanUtils.copyProperties(e, vo);
                return vo;
            })
            .toList();
    voPage.setRecords(records);
    return Result.ok(voPage);
}

@Operation(summary = "关联下拉选项（通用，按 ref_table 远程搜索）")
@GetMapping("/options")
public Result<List<Map<String, Object>>> options(@RequestParam("refTable") String refTable,
                                                @RequestParam(value = "label", required = false) String label,
                                                @RequestParam(value = "keyword", required = false) String keyword) {
    if (refTable == null || !refTable.matches("[A-Za-z0-9_]+")) {
        throw new BusinessException(400, "非法关联表名");
    }
    String labelCol = label == null || !label.matches("[A-Za-z0-9_]+") ? "name" : label;
    String base = "SELECT id, " + labelCol + " AS label FROM " + refTable;
    String like = keyword == null || keyword.isBlank() ? null : "%" + keyword.trim() + "%";
    // 无关键字是「列表页翻译 ID 为名称」，要一次拉够；有关键字是下拉搜索，20 条足够
    int limit = like == null ? 500 : 20;
    String sql = base + " WHERE deleted = 0" + (like == null ? "" : " AND " + labelCol + " LIKE ?")
            + " ORDER BY id DESC LIMIT " + limit;
    try {
        return Result.ok(like == null
                ? jdbcTemplate.queryForList(sql)
                : jdbcTemplate.queryForList(sql, like));
    } catch (Exception e) {
        // 关联表没有 deleted 列（如关联表）时降级为不带软删条件
        String fallback = base + (like == null ? "" : " WHERE " + labelCol + " LIKE ?")
                + " ORDER BY id DESC LIMIT " + limit;
        return Result.ok(like == null
                ? jdbcTemplate.queryForList(fallback)
                : jdbcTemplate.queryForList(fallback, like));
    }
}

@Operation(summary = "导出用户-岗位关联 Excel（按查询条件过滤；不传条件导出全部）")
@PostMapping("/export")
public ResponseEntity<byte[]> export(@RequestBody(required = false) IdUserPositionPageDTO query) throws IOException {
    // 复用列表页的筛选口径：导出的行必须和用户在页面上看到的一致，
    // 否则「筛出 20 条、导出 2000 条」会被当成 bug。
    LambdaQueryWrapper<IdUserPosition> wrapper = new LambdaQueryWrapper<>();
    if (query != null) {
    }
    wrapper.orderByDesc(IdUserPosition::getId);
    List<IdUserPosition> rows = idUserPositionService.list(wrapper);
    try (Workbook wb = new XSSFWorkbook(); ByteArrayOutputStream bos = new ByteArrayOutputStream()) {
        Sheet sheet = wb.createSheet("用户-岗位关联");
        Row header = sheet.createRow(0);
        header.createCell(0).setCellValue("用户");
        header.createCell(1).setCellValue("岗位");
        int rowIndex = 1;
        for (IdUserPosition e : rows) {
            Row row = sheet.createRow(rowIndex++);
            row.createCell(0).setCellValue(cellNum(e.getUserId()));
            row.createCell(1).setCellValue(cellNum(e.getPositionId()));
        }
        wb.write(bos);
        String fileName = URLEncoder.encode("用户-岗位关联.xlsx", StandardCharsets.UTF_8).replace("+", "%20");
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename*=UTF-8''" + fileName)
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .body(bos.toByteArray());
    }
}

@Operation(summary = "根据ID查询用户-岗位关联")
@GetMapping("/{id}")
public Result<IdUserPositionVO> getById(@PathVariable("id") Long id) {
    IdUserPosition entity = idUserPositionService.getById(id);
    if (entity == null) {
        return Result.ok(null);
    }
    IdUserPositionVO vo = new IdUserPositionVO();
    BeanUtils.copyProperties(entity, vo);
    return Result.ok(vo);
}

@Operation(summary = "新增用户-岗位关联")
@Log(title = "用户-岗位关联", type = "INSERT")
@PostMapping
public Result<Void> add(@RequestBody IdUserPositionSaveDTO dto) {
    IdUserPosition entity = new IdUserPosition();
    BeanUtils.copyProperties(dto, entity);
    idUserPositionService.save(entity);
    return Result.ok();
}

@Operation(summary = "修改用户-岗位关联")
@Log(title = "用户-岗位关联", type = "UPDATE")
@PutMapping
public Result<Void> update(@RequestBody IdUserPositionSaveDTO dto) {
    IdUserPosition entity = new IdUserPosition();
    BeanUtils.copyProperties(dto, entity);
    idUserPositionService.updateById(entity);
    return Result.ok();
}

@Operation(summary = "删除用户-岗位关联")
@Log(title = "用户-岗位关联", type = "DELETE")
@DeleteMapping("/{id}")
public Result<Void> delete(@PathVariable("id") Long id) {
    idUserPositionService.removeById(id);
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
