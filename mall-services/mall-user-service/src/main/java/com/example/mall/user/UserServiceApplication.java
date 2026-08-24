package com.example.mall.user;

import com.example.mall.common.util.EncryptHandler;
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * TODO
 *
 * @version 1.0
 * @Author lee
 * @Since 1.0
 * @date 2026/7/8
 */
@SpringBootApplication(scanBasePackages = "com.example.mall")
@MapperScan(value = "com.example.mall.user.mapper")
public class UserServiceApplication {
public static void main(String[] args){
    SpringApplication.run(UserServiceApplication.class, args);
}
}
