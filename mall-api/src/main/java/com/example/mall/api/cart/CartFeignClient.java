package com.example.mall.api.cart;

import com.example.mall.api.cart.factory.CartFallbackFactory;
import com.example.mall.common.util.vo.Result;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

/**
 * TODO
 *
 * @version 1.0
 * @Author lee
 * @Since 1.0
 * @date 2026/7/26
 */
@FeignClient(
        contextId = "cart-feign",
        name = "mall-cart-service",
        fallbackFactory = CartFallbackFactory.class

)
public interface CartFeignClient {
    @DeleteMapping("/cart/deleteBatch")
    Result removeCart(@RequestBody List<String> ids);
}
