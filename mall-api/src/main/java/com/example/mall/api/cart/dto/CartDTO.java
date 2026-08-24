package com.example.mall.api.cart.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * TODO
 *
 * @version 1.0
 * @Author lee
 * @Since 1.0
 * @date 2026/7/24
 */
@Data
public class CartDTO implements Serializable {
    private static final long serialVersionUID = 1L;
    private String id;
    private String userId;
    private String skuName;
    private Double price;
    private String image;
    private String skuId;
    private Integer quantity;
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private LocalDateTime createTime;
}
