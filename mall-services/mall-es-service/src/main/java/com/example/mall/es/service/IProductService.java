package com.example.mall.es.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.example.mall.api.product.dto.ProductQueryDTO;

/**
 * TODO
 *
 * @version 1.0
 * @Author lee
 * @Since 1.0
 * @date 2026/8/13
 */
public interface IProductService {
    /**
     * 商品分页查询
     * @param queryDTO
     * @return
     */
    IPage page(ProductQueryDTO queryDTO);
}
