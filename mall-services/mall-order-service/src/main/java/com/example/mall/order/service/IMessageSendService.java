package com.example.mall.order.service;

import java.util.List;

/**
 * TODO
 *
 * @version 1.0
 * @Author lee
 * @Since 1.0
 * @date 2026/8/6
 */
public interface IMessageSendService {
    /**
     * 发送删除购物车事务消息
     * @param transactionId 事务ID
     * @param cartIds 待删除购物车ID集合
     */
    void sendDeleteCartMsg(String transactionId, List<String> cartIds);

    /**
     * 发送订单回查事务消息
     * @param userId 用户ID
     * @param orderId 订单ID
     */
    void sendOrderCheckMsg(Long userId,String orderId);
}
