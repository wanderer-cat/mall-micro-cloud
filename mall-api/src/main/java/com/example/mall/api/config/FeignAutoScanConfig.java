package com.example.mall.api.config;

import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Configuration;

/**
 * TODO
 *
 * @version 1.0
 * @Author lee
 * @Since 1.0
 * @date 2026/7/17
 */
@Configuration
@EnableFeignClients(basePackages = "com.example.mall.api")
public class FeignAutoScanConfig {
    // 公共模块统一开启Feign扫描，全局生效
}
