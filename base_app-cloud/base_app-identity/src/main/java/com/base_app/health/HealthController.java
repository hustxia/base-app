package com.base_app.health;

import com.base_app.common.result.Result;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * 坑库8：/health 必须在服务里真实存在且返回 Result.ok(...)，网关已配路由。
 */
@RestController
public class HealthController {

    @GetMapping("/health")
    public Result<Map<String, Object>> health() {
        Map<String, Object> data = new LinkedHashMap<>();
        data.put("status", "UP");
        data.put("service", "base-app-identity");
        data.put("time", LocalDateTime.now().toString());
        return Result.ok(data);
    }
}
