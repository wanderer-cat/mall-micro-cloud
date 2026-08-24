package com.example.mall.es;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration;

/**
 * TODO
 *
 * @version 1.0
 * @Author lee
 * @Since 1.0
 * @date 2026/8/12
 */
@SpringBootApplication(scanBasePackages = "com.example.mall",exclude = {DataSourceAutoConfiguration.class})
public class EsServiceApplication {
    public static void main(String[] args) {
        SpringApplication.run(EsServiceApplication.class, args);
    }
}
