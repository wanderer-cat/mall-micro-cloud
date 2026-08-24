package com.example.mall.consumer.handler;



import com.alibaba.fastjson2.JSON;
import com.example.mall.api.cart.CartFeignClient;
import com.example.mall.common.constant.ResultCodeEnum;
import com.example.mall.common.exception.BusinessException;
import com.example.mall.common.util.JsonUtils;
import com.example.mall.common.util.MqHeaderUtil;
import com.example.mall.common.util.vo.Result;
import io.swagger.v3.core.util.Json;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.messaging.Message;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.function.Consumer;

@Component
@Slf4j
public class DeleteCartHandler {
    @Autowired
    private CartFeignClient cartFeignClient;
    @Autowired
    private MqHeaderUtil mqHeaderUtil;
    @Autowired
    private RedisTemplate<String, Object> redisTemplate;
    @Bean
    public Consumer<Message<String>>deleteCartInput(){
        return message->{
            //获取消息
            //获取RocketMQ事务ID，用于幂等判断
            String key=(String) message.getHeaders().get("TRANSACTION_ID");
            String lockKey="que:lock:cart"+key;
            //获取消息体
            String bodyStr=message.getPayload();
           // List<String>cartIdList= JSON.parseArray(bodyStr,String.class);
           // List<String>cartIdList= JsonUtils.toList(bodyStr,String.class);
            List<String>cartIdList=new ArrayList<>();
            try{
                cartIdList=JSON.parseArray(bodyStr,String.class);
            }catch (Exception e){
            log.error("非数组消息解析失败，值直接加入集合");
            cartIdList.add(bodyStr);
            }
            //幂等性校验
            Boolean acquired=redisTemplate.opsForValue().setIfAbsent(lockKey,"1",30, TimeUnit.SECONDS);
            if(!Boolean.TRUE.equals(acquired)){
                return;
            }
            //删除购物车
            try {
                //恢复Web请求上下文，解决Feign RequestAttributes null
                String headerJson=(String) message.getHeaders().get("MQ_HTTP_HEADER");
                Map<String,Object>headerMap=JSON.parseObject(headerJson);
              mqHeaderUtil.buildMockRequestContext(headerMap);
               //远程调用删除购物车
                Result result=cartFeignClient.removeCart(cartIdList);
                if (!ResultCodeEnum.SUCCESS.getCode().equals(result.getCode())){
                    throw new BusinessException(result.getCode(),result.getMsg());
                }
                log.info("删除购物车成功");
            }catch (Exception e){
                log.error("删除购物车失败",e);
                //抛出异常触发重试，达到最大值进入死信
                throw new RuntimeException("消费删除购物车消息异常",e);
            }finally {
                //必须清理ThreadLocal，线程池复用防串上下文
                mqHeaderUtil.clearContext();
            }
        };
    }
}