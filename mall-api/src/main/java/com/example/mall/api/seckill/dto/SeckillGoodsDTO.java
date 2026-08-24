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
public class SeckillGoodsDTO implements Serializable {

    private static final long serialVersionUID = 1L;
    private Integer id;
    private String spuId;
    private String skuId;
    private String skuName;
    private String image;
    private Integer price;
    private Integer secki11Price;
    private Integer num;
    private Integer storeCount;
    private String content;
    private Integer activityId;
}
