package com.example.mall.service.impl;

import com.alibaba.csp.sentinel.annotation.SentinelResource;
import com.example.mall.service.IProductService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

/**
 * TODO
 *
 * @version 1.0
 * @Author lee
 * @Since 1.0
 * @date 2026/7/21
 */
@Service
@Slf4j
public class ProductServiceImpl implements IProductService {
    @SentinelResource("stockCheck") // 标识资源
    @Override
    public void stockCheck(String type) {
        log.info(type);
    }
}
