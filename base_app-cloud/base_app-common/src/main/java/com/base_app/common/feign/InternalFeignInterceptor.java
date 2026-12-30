package com.base_app.common.feign;

import feign.RequestInterceptor;
import feign.RequestTemplate;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

/**
 * 坑库6（两头都做的"Feign 这一头"）：
 *   - 普通外部调用：透传调用方 Authorization 到下游；
 *   - /inner 前缀：跳过 Authorization，改塞 X-Internal-Token。
 */
@Component
public class InternalFeignInterceptor implements RequestInterceptor {

    @Value("${app.internal.token:baseapp-internal}")
    private String internalToken;

    @Override
    public void apply(RequestTemplate template) {
        String url = template.url() == null ? "" : template.url();
        if (url.contains("/inner")) {
            template.header("X-Internal-Token", internalToken);
            return;  // 内部调用不转发用户态 Authorization
        }
        if (RequestContextHolder.getRequestAttributes() instanceof ServletRequestAttributes attrs) {
            HttpServletRequest request = attrs.getRequest();
            String authorization = request.getHeader("Authorization");
            if (authorization != null && !authorization.isBlank()) {
                template.header("Authorization", authorization);
            }
        }
    }
}
