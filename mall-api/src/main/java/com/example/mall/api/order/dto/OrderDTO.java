package com.example.mall.api.order.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

/**
 * TODO
 *
 * @version 1.0
 * @Author lee
 * @Since 1.0
 * @date 2026/7/28
 */
@Schema(description = "订单数据")
@Data
public class OrderDTO implements Serializable {
    private static final long serialVersionUID = 1L;
    @Schema(description = "订单编号")
    private Long orderId;
    @Schema(description = "下单时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private LocalDateTime createTime;
    @Schema(description = "总金额")
    private Double totalAmount;
    @Schema(description = "订单明细")
    private List<OrderItemsDTO> orderItemsList;
}
