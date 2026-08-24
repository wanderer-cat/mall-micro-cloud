package com.example.mall.api.seckill.dto;

import lombok.Data;

import java.io.Serializable;

/**
 * TODO
 *
 * @version 1.0
 * @Author lee
 * @Since 1.0
 * @date 2026/8/17
 */
@Data
public class SeckillGoodsUpdateDTO implements Serializable {
    private static final long serialVersionUID = 1L;
    private Integer id;
    private Integer secki11Price;
    private Integer num;
    private Integer storeCount;
    private Integer activityId;
}
