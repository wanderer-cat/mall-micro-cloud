package com.example.mall.api.cart.dto;

import io.swagger.v3.oas.annotations.media.Schema;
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
@Schema(description = "购物车创建参数")
@Data
public class CartCreateDTO implements Serializable {
  @Schema(description = "编号")
    private String id;
    @Schema(description = "用户ID")
    private String userId;
    @Schema(description = "商品名称")
    private String skuName;
    @Schema(description = "价格")
    private Double price;
    @Schema(description = "图片")
    private String image;
   @Schema(description = "商品ID")
    private String skuId;
    @Schema(description = "数量")
    private Integer quantity;
   @Schema(description = "创建时间")
    private LocalDateTime createTime;


   public String getId() {
       return userId+"-"+skuId;
   }
   public LocalDateTime getCreateTime() {
       return LocalDateTime.now();
   }

}
