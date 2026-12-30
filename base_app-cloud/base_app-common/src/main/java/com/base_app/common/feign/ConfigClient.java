package com.base_app.common.feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.Map;

/**
 * base-app-config 内部调用契约（坑库5：返回裸类型，与下游 /inner 端点签名一致）。
 * url 用配置属性，默认直连本机端口；无注册中心也能跑。
 */
@FeignClient(name = "base-app-config", url = "${feign.config.url:http://localhost:8202}",
        path = "/inner/config")
public interface ConfigClient {

    @GetMapping("/ping")
    String ping();

    @GetMapping("/info")
    Map<String, Object> info();
}
