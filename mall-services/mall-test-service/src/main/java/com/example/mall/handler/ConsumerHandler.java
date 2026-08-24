package com.example.mall.handler;

import com.example.mall.common.util.vo.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.integration.support.MessageBuilder;
import org.springframework.messaging.Message;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.Map;
import java.util.Random;
import java.util.concurrent.TimeUnit;
import java.util.function.Consumer;

/**
 * TODO
 *
 * @version 1.0
 * @Author lee
 * @Since 1.0
 * @date 2026/8/3
 */
//@Configuration
public class ConsumerHandler {
    @Bean
    public Consumer<Message<String>> testInput() {
        return message -> {

            String payload = message.getPayload();
            System.out.println("testInput消息: " + payload);
            Map<String, Object> headers = message.getHeaders();
            for (Map.Entry<String, Object>entry: headers.entrySet()){
    System.out.println("消息头: " + entry.getKey() + " : " + entry.getValue());
}
            System.out.println("消息头全部"+ headers);

        };
    }
    @Bean
    public Consumer<Message<String>> testInput1() {
        return message -> {
            String payload = message.getPayload();
            Map<String, Object> headers = message.getHeaders();
            if ("test".equals(headers.get("ROCKET_TAGS"))){
                System.out.println("testInput1消息: " + payload);
            }
        };
    }
    @Bean
    public Consumer<Message<String>> testMultipleInputOne() {
        return message -> {
            String payload = message.getPayload();
            Map<String, Object> headers = message.getHeaders();
            System.out.println("消费者1收到消息: " + payload + ", 队列编号: " +headers.get("ROCKET_MQ_QUEUE_ID"));
        };
    }
    @Bean
    public Consumer<Message<String>> testMultipleInputTwo() {
        return message -> {
            String payload = message.getPayload();
            Map<String, Object> headers = message.getHeaders();
            System.out.println("消费者2收到消息: " + payload + ", 队列编号: " +headers.get("ROCKET_MQ_QUEUE_ID"));
        };
    }
    @Bean
    public Consumer<Message<String>> testMultipleInputThree() {
        return message -> {
            String payload = message.getPayload();
            Map<String, Object> headers = message.getHeaders();
            System.out.println("消费者3收到消息: " + payload + ", 队列编号: " +headers.get("ROCKET_MQ_QUEUE_ID"));
        };
    }
    @Autowired
    private RedisTemplate<String, Object> redisTemplate;

    @Bean
    public Consumer<Message<String>> testOrderInput() {
        return message -> {
            String payload = message.getPayload();
            Map<String, Object> headers = message.getHeaders();
            String key = (String) headers.get("KES");
            String lockKey = "que:lock:" + key;
            Boolean acquired = redisTemplate.opsForValue().setIfAbsent(lockKey, "1", 20, TimeUnit.SECONDS);
            if(Boolean.TRUE.equals(acquired)){
                System.out.println("订单创建成功:" + payload);
            }else {
                System.out.println("订单创建失败:" + payload + "已重复创建");
            }
        };
    }
}