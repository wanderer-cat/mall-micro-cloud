package com.example.mall.controller;

import com.example.mall.domain.dto.ConnectDTO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * TODO
 *
 * @version 1.0
 * @Author lee
 * @Since 1.0
 * @date 2026/7/14
 */
@RestController
@Slf4j

public class TestController {
    @Autowired
    private ConnectDTO connect;
    @GetMapping("/connect")
    public ConnectDTO getConnect(){
        log.info("========获取连接信息=========");
        return connect;
    }
}
