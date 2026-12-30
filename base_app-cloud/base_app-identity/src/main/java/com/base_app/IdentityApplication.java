package com.base_app;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

/**
 * base-app-identity 服务启动类。
 * 坑库2：scanBasePackages="com.base_app" 父包一把抓；注入 Feign 客户端的服务开 @EnableFeignClients。
 */
@SpringBootApplication(scanBasePackages = "com.base_app")
@EnableFeignClients(basePackages = "com.base_app.common.feign")

@MapperScan(markerInterface = com.baomidou.mybatisplus.core.mapper.BaseMapper.class,
        basePackages = {"com.base_app.mapper", "com.base_app.system"})
public class IdentityApplication {

    public static void main(String[] args) {
        SpringApplication.run(IdentityApplication.class, args);
    }
}
