package com.example.mall.controller;

import com.alibaba.csp.sentinel.annotation.SentinelResource;
import com.alibaba.csp.sentinel.slots.block.BlockException;
import com.alibaba.csp.sentinel.slots.block.degrade.DegradeException;
import com.alibaba.csp.sentinel.slots.block.flow.FlowException;
import com.example.mall.aop.util.ProductSentinelHandler;
import com.example.mall.common.exception.BusinessException;
import com.example.mall.service.IProductService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/**
 * TODO
 *
 * @version 1.0
 * @Author lee
 * @Since 1.0
 * @date 2026/7/21
 */
@Slf4j
@RestController
@RequestMapping("/product")
public class ProductController {
    @Autowired
    private IProductService productService;
    @PostMapping("/seckill")
    @SentinelResource("seckill")
    public String seckill() {
        productService.stockCheck("秒杀订单");
        return "秒杀成功";
    }
    @PostMapping("/order")
    @SentinelResource("order")
    public String order() {
        productService.stockCheck("普通订单");
        return "创建成功";
    }
    @GetMapping("/detail")
    @SentinelResource("productDetail")
    public String getProductDetail(
            @RequestParam Long productId,
            @RequestParam Long userId
    ) {
        log.info("商品详情查询，商品ID:{}，用户ID:{}", productId, userId);
        return "商品ID:" + productId + " 详情数据";
    }
    @GetMapping("/productStockCheck")
    @SentinelResource(
            value = "productStockCheck", // 核心：Sentinel识别的资源名
            blockHandler = "resourceBlockHandler" ,// 限流/熔断拦截兜底
            fallback =  "resourceBlockHandler",//运行时异常
            blockHandlerClass = ProductSentinelHandler.class,
            fallbackClass = ProductSentinelHandler.class

    )
    public String productStockCheck (Long productId) throws InterruptedException {
        // 模拟慢调用（用于测试熔断降级，耗时400-600ms）
        int time = (int)(Math.random() * 200) + 400;
        log.info("模拟慢调用，耗时{}", time);
        Thread.sleep(time);
        return "库存校验正常，商品ID：" + productId;
    }
}
