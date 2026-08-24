package com.example.mall.order.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.mall.api.order.dto.OrderDTO;
import com.example.mall.api.order.dto.OrderQueryDTO;
import com.example.mall.order.domain.entity.OrderInfo;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 * <p>
 * 订单表 服务类
 * </p>
 *
 * @author lee
 * @since 2026-07-26
 */
public interface IOrderInfoService extends IService<OrderInfo> {
    /**
     * 按条件分页查询订单
     * @param query
     */
    Page<OrderDTO>page(OrderQueryDTO query);

    /**
     * 获取订单状态
     * @param orderId
     */
    int getOrderStatus(String orderId);
}
