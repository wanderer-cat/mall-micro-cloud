package com.example.mall.seckill.service;

import java.util.List;

/**
 * TODO
 *
 * @version 1.0
 * @Author lee
 * @Since 1.0
 * @date 2026/8/17
 */
public interface IPageService {
    List<String> generateProductTemplate(Integer activityId) throws Exception;
}
