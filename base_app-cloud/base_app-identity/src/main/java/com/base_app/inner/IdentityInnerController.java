package com.base_app.inner;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * 服务间内部端点（坑库5：返回裸类型，不包 Result；Feign 签名与之严格一致）。
 * 坑库6：/inner/** 已在 AuthContextFilter 白名单，鉴权走 X-Internal-Token + 网关过滤器。
 */
@RestController
@RequestMapping("/inner/identity")
public class IdentityInnerController {

    /** 裸 String，供 Feign String ping() 对齐 */
    @GetMapping("/ping")
    public String ping() {
        return "pong";
    }

    /** 裸 Map，供 Feign Map<String,Object> 对齐 */
    @GetMapping("/info")
    public Map<String, Object> info() {
        Map<String, Object> data = new LinkedHashMap<>();
        data.put("service", "base-app-identity");
        data.put("status", "UP");
        return data;
    }
}
