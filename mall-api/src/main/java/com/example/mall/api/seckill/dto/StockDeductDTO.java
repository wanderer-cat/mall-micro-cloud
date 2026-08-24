package com.example.mall.api.seckill.dto;

import lombok.Data;

/**
 * TODO
 *
 * @version 1.0
 * @Author lee
 * @Since 1.0
 * @date 2026/8/18
 */
@Data
public class StockDeductDTO {
    private Integer activityId;
    private Long skuId;
    private Integer quantity = 1;
}
