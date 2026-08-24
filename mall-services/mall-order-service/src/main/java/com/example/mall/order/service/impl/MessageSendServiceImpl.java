package com.example.mall.order.service.impl;


import com.alibaba.fastjson2.JSON;
import com.example.mall.common.util.MqHeaderUtil;
import com.example.mall.order.service.IMessageSendService;
import org.apache.ibatis.javassist.compiler.ast.StringL;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.stream.function.StreamBridge;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.integration.support.MessageBuilder;
import org.springframework.messaging.Message;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;

@Service
public class MessageSendServiceImpl implements IMessageSendService {
    public static final String DELETE_CART_CHANNEL = "deleteCart-out-0";
    public static final String ORDER_CHECK_CHANNEL = "orderCheck-out-0";
    @Autowired
    private StreamBridge streamBridge;
    @Autowired
    private MqHeaderUtil mqHeaderUtil;
    @Autowired
    private RedisTemplate<String, Object> redisTemplate;
    public void sendDeleteCartMsg(String transactionId, List<String> cartIds) {
        // 1. 安全检测
        if(cartIds == null || cartIds.isEmpty()){
            return;
        }
        String lockKey = "req:lock:cart" + transactionId;
        // 2. 获取当前Web请求头，存入消息透传给消费端Feign
        Map<String, String> headers = mqHeaderUtil.extractHttpHeaders();
        Boolean absent = redisTemplate.opsForValue().setIfAbsent(lockKey, "1",30, TimeUnit.MINUTES);
        String mqHhttpHeadrs = JSON.toJSONString(headers);
        String body = JSON.toJSONString(cartIds);
        // 3. 构建事务消息，把header存入消息properties
        Message message = MessageBuilder
                .withPayload(body)
                .setHeader("MQ_HTTP_HEADER", mqHhttpHeadrs)
                .setHeader("TRANSACTION_ID", transactionId)
                .setHeader("KEYS",transactionId)
                .build();

        // 4. 发送消息
        streamBridge.send(DELETE_CART_CHANNEL,message);
    }

    @Override
    public void sendOrderCheckMsg(Long userId, String orderId) {
        // 1. 构建事务ID
        String transactionId = orderId + "_" + userId;
        // 2. 构建事务消息，把header存入消息头
        Message message = MessageBuilder
                .withPayload(orderId)
                .setHeader("TRANSACTION_ID", transactionId)
                .setHeader("DELAY", 4)
                .build();
        // 3. 发送消息
        String lockKey = "req:lock:check" + transactionId;
        if(redisTemplate.opsForValue().setIfAbsent(lockKey,"1",30, TimeUnit.MINUTES)){
            streamBridge.send(ORDER_CHECK_CHANNEL,message);
        }
    }
}
