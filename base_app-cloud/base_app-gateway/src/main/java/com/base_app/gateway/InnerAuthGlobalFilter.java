package com.base_app.gateway;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.core.Ordered;
import org.springframework.core.io.buffer.DataBuffer;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

import java.nio.charset.StandardCharsets;

/**
 * 坑库4：/inner/** 不能因为"没匹配路由"直接 404。
 * 网关已配 /inner/** 兜底路由（进过滤器链），本过滤器对缺少内部令牌的请求返回 403。
 */
@Component
public class InnerAuthGlobalFilter implements GlobalFilter, Ordered {

    @Value("${app.internal.token:baseapp-internal}")
    private String internalToken;

    @Override
    public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {
        String path = exchange.getRequest().getPath().value();
        if (path.startsWith("/inner/")) {
            String token = exchange.getRequest().getHeaders().getFirst("X-Internal-Token");
            if (!internalToken.equals(token)) {
                var response = exchange.getResponse();
                response.setStatusCode(HttpStatus.FORBIDDEN);
                response.getHeaders().setContentType(MediaType.APPLICATION_JSON);
                byte[] body = "{\"code\":403,\"msg\":\"forbidden\"}".getBytes(StandardCharsets.UTF_8);
                DataBuffer buffer = response.bufferFactory().wrap(body);
                return response.writeWith(Mono.just(buffer));
            }
        }
        return chain.filter(exchange);
    }

    @Override
    public int getOrder() {
        return Ordered.HIGHEST_PRECEDENCE + 20;
    }
}
