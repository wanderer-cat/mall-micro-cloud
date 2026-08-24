package com.example.mall;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration;
import org.springframework.cloud.openfeign.EnableFeignClients;

/**
 * TODO
 *
 * @version 1.0
 * @Author lee
 * @Since 1.0
 * @date 2026/6/22
 */
@SpringBootApplication(scanBasePackages = "com.example.mall",exclude ={DataSourceAutoConfiguration.class})
// 启用Feign客户端
public class TestServiceApplication {
public static void main(String[] args) {
    SpringApplication.run(TestServiceApplication.class, args);
}
}
