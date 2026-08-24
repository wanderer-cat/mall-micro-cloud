package com.example.mall.order.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.mall.api.order.dto.OrderCreateDTO;
import com.example.mall.api.order.dto.OrderDTO;
import com.example.mall.api.order.dto.OrderQueryDTO;
import com.example.mall.api.pay.dto.PayCreateDTO;

/**
 * TODO
 *
 * @version 1.0
 * @Author lee
 * @Since 1.0
 * @date 2026/7/26
 */
public interface IOrderService {
    /**
     * 生成订单
     * @param orderCreateDTO
     * @throws Exception
     */
    PayCreateDTO create(OrderCreateDTO orderCreateDTO) throws Exception;
    /**
     * 按条件分页查询订单
     * @param query
     */
    Page<OrderDTO> page(OrderQueryDTO query);

    /**
     * 按订单ID删除订单
     * @param orderId
     * @return
     */
    void removeById(Long orderId);
}
