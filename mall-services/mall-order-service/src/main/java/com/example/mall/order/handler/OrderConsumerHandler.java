package com.example.mall.order.handler;


import com.example.mall.api.pay.AlipayFeignClient;
import com.example.mall.common.constant.ResultCodeEnum;
import com.example.mall.common.constant.TradeEnum;
import com.example.mall.common.exception.BusinessException;
import com.example.mall.common.util.JsonUtils;
import com.example.mall.common.util.MqHeaderUtil;
import com.example.mall.common.util.vo.Result;
import com.example.mall.order.domain.entity.OrderInfo;
import com.example.mall.order.service.IOrderInfoService;
import com.example.mall.order.service.IOrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.stream.function.StreamBridge;
import org.springframework.context.annotation.Bean;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.messaging.Message;
import org.springframework.stereotype.Component;

import java.util.concurrent.TimeUnit;
import java.util.function.Consumer;

/**
 * TODO
 *
 * @version 1.0
 * @Author lee
 * @Since 1.0
 * @date 2026/8/10
 */
@Component
public class OrderConsumerHandler {
    @Autowired
    private IOrderService orderService;
    @Autowired
    private IOrderInfoService orderInfoService;
    @Autowired
    private RedisTemplate<String, Object> redisTemplate;
    @Autowired
    private StreamBridge streamBridge;
    @Autowired
    private AlipayFeignClient alipayFeignClient;
    @Autowired
    private MqHeaderUtil mqHeaderUtil;
    @Bean
    public Consumer<Message<String>>updateOrderStatusInput(){
        return message -> {
            // 获取消息
            //获取事务id，用于幂等判断
            String key=( String)message.getHeaders().get("TRANSACTION_ID");
            String lockKey="que:lock:update"+key;
            //获取消息体
            String bodyStr=new String(message.getPayload());
            OrderInfo orderInfo= JsonUtils.toObj(bodyStr, OrderInfo.class);
            //幂等性判断
            Boolean acquired = redisTemplate.opsForValue().setIfAbsent(lockKey, "1",30, TimeUnit.MINUTES);
            if (!Boolean.TRUE.equals( acquired)){
                return;
            }
            //更新订单状态
            orderInfoService.updateById(orderInfo);
        };
    }
    @Bean
    public Consumer<Message<String>>orderCheckInput(){
        return message -> {
            // 获取消息
            //获取消息体
            String bodyStr=new String(message.getPayload());
            //获取事务id，用于幂等判断
            String key=( String)message.getHeaders().get("TRANSACTION_ID");
            String lockKey="que:lock:check"+key;
            //幂等性判断
            Boolean acquired = redisTemplate.opsForValue()
                    .setIfAbsent(lockKey, "1",30, TimeUnit.MINUTES);
            if (!Boolean.TRUE.equals( acquired)){
                return;
            }
            //订单回查,检查订单状态，如果订单已支付则返回，否则去存根表查询订单存根
            //如果存根存在，则修改订单状态为待发货并返回
            //否则去支付宝查询订单状态，如果订单已支付，则写订单存根并修改订单状态为待发货并返回
            //订单未支付，删除订单


            //检查订单状态
         int orderStatus = orderInfoService.getOrderStatus(bodyStr);
            if (orderStatus>0){
                return;
            }
            //去存根表查询订单存根，去支付宝查询订单状态
            try {
                MqHeaderUtil.buildMockRequestContext();
            Result result = alipayFeignClient.queryPaymentResult(bodyStr);
            if (result.getCode()!=200){
                throw new BusinessException(ResultCodeEnum.FAIL);
            }
            if(TradeEnum.TRADE_FAIL.equals(result.getData())){
                //删除订单
                orderService.removeById(Long.valueOf(bodyStr));
            }else if(TradeEnum.TRADE_SUCCESS.equals(result.getData())){
                //修改订单状态
                OrderInfo orderInfo=new OrderInfo();
                orderInfo.setOrderId(bodyStr);
                orderInfo.setStatus(1);
                orderInfoService.updateById(orderInfo);
            }
            } catch (Exception e) {
                throw new BusinessException(ResultCodeEnum.FAIL);
            }finally {
                MqHeaderUtil.clearContext();
            }
            };
        }
}
