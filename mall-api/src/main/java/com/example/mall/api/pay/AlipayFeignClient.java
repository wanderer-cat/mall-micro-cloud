package com.example.mall.api.pay;

import com.example.mall.common.util.vo.Result;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

/**
 * TODO
 *
 * @version 1.0
 * @Author lee
 * @Since 1.0
 * @date 2026/8/11
 */
@FeignClient(name = "mall-pay-service",
        contextId = "alipay-feign")
public interface AlipayFeignClient {
    @GetMapping("/alipay/payment/query/{orderId}")
    Result queryPaymentResult(@PathVariable("orderId") String orderId) throws Exception;
}
