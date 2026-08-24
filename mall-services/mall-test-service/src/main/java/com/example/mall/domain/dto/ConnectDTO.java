package com.example.mall.domain.dto;

import lombok.Data;
import lombok.ToString;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

/**
 * TODO
 *
 * @version 1.0
 * @Author lee
 * @Since 1.0
 * @date 2026/7/14
 */
@Component
@ConfigurationProperties(prefix = "connect")
@Data
@ToString
public class ConnectDTO{
    @Value("${connect.timeout}")
    private Long timeOut;
    private Long online;
}
