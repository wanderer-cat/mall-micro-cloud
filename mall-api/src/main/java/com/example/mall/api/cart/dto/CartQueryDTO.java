package com.example.mall.api.cart.dto;

import lombok.Data;

import java.io.Serializable;

/**
 * TODO
 *
 * @version 1.0
 * @Author lee
 * @Since 1.0
 * @date 2026/7/24
 */
@Data
public class CartQueryDTO implements Serializable {
    private static final long serialVersionUID = 1L;
    private String userId;
    private String skuName;
    private Double minPrice;
    private Double maxPrice;

    private Integer pageNum = 1;
    private Integer pageSize = 10;
}
