package com.example.mall.pay.service;

/**
 * TODO
 *
 * @version 1.0
 * @Author lee
 * @Since 1.0
 * @date 2026/8/10
 */
public interface IMessageSendService {
    /**
     * 发送修改订单状态事务消息
     * @param orderId 订单ID
     */
    void sendUpdateStatusMsg(String orderId,String transactionId);
}
