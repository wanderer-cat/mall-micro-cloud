package com.example.mall.order.service;

import com.example.mall.api.order.dto.OrderItemsDTO;
import com.example.mall.order.domain.entity.OrderItems;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;

/**
 * <p>
 * 订单中所包含的商品 服务类
 * </p>
 *
 * @author lee
 * @since 2026-07-26
 */
public interface IOrderItemsService extends IService<OrderItems> {
    /**
     * 根据订单编号查询订单中所包含的商品
     * @param orderId 订单编号
     * @return 订单中所包含的商品
     */
List<OrderItemsDTO> listByOrderId(Long orderId);
    /**
     * 按订单ID删除订单明细
     * @param orderId
     */
    void removeByOrderId(Long orderId);
}
