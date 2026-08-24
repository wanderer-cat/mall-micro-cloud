package com.example.mall.api.pay.dto;

import lombok.Data;

/**
 * TODO
 *
 * @version 1.0
 * @Author lee
 * @Since 1.0
 * @date 2026/8/10
 */
@Data
public class PayCreateDTO {
        private String orderId; // 订单ID
        private String subject; // 订单标题
        private String body; // 订单描述
        private Double totalAmount; // 订单金额
    }

