package com.example.mall.product.service;

/**
 * TODO
 *
 * @version 1.0
 * @Author lee
 * @Since 1.0
 * @date 2026/7/23
 */
public interface IPageService {
    /**
     * 生成静态页面
     * @param spuId
     * @return
     */
    String generateProductTemplate(Long spuId) throws Exception;
}
