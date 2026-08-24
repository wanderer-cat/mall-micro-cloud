package com.example.mall.search;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration;

/**
 * TODO
 *
 * @version 1.0
 * @Author lee
 * @Since 1.0
 * @date 2026/8/22
 */
@SpringBootApplication(scanBasePackages = "com.example.mall",exclude = {DataSourceAutoConfiguration.class})
public class AiSearchServiceApplication {
    public static void main(String[] args) {
        SpringApplication.run(AiSearchServiceApplication.class, args);
    }
}
