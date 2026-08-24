package com.example.mall.pay.service.impl;

import com.alibaba.fastjson2.JSON;
import com.example.mall.api.order.dto.OrderInfoUpdateDTO;
import com.example.mall.pay.service.IMessageSendService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.stream.function.StreamBridge;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.integration.support.MessageBuilder;
import org.springframework.messaging.Message;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.concurrent.TimeUnit;

/**
 * TODO
 *
 * @version 1.0
 * @Author lee
 * @Since 1.0
 * @date 2026/8/10
 */
@Service
public class MessageSendServiceImpl implements IMessageSendService {
    public static final String UPDATE_ORDER_CHANNEL = "updateOrderOutput-out-0";
    @Autowired
    private StreamBridge streamBridge;
    @Autowired
    private RedisTemplate<String, Object> redisTemplate;

    @Override
    public void sendUpdateStatusMsg(String orderId,String transactionId) {
        // 2. 构建消息体
        OrderInfoUpdateDTO orderInfoUpdateDTO = new OrderInfoUpdateDTO();
        orderInfoUpdateDTO.setOrderId(orderId);
        orderInfoUpdateDTO.setStatus(1); // 待发货
        orderInfoUpdateDTO.setPayType(1); // 支付方式：支付宝
        orderInfoUpdateDTO.setTransactionId("200000000000");
        orderInfoUpdateDTO.setPaymentTime(LocalDateTime.now()); // 支付时间
        String body = JSON.toJSONString(orderInfoUpdateDTO);
        // 3. 构建事务消息，把header存入消息头
        Message message = MessageBuilder
                .withPayload(body)
                .setHeader("TRANSACTION_ID", orderId)
                .build();

        // 4. 发送消息
        String lockKey = "req:lock:update" + orderId;
        if(redisTemplate.opsForValue().setIfAbsent(lockKey,"1",30, TimeUnit.SECONDS)){
            streamBridge.send(UPDATE_ORDER_CHANNEL,message);
        }
    }
}
