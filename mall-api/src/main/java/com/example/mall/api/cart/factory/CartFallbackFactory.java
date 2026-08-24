package com.example.mall.api.cart.factory;

import com.example.mall.api.cart.CartFeignClient;
import com.example.mall.api.cart.dto.CartDTO;
import com.example.mall.common.util.vo.Result;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cloud.openfeign.FallbackFactory;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * TODO
 *
 * @version 1.0
 * @Author lee
 * @Since 1.0
 * @date 2026/7/29
 */
@Slf4j
@Component
public class CartFallbackFactory implements FallbackFactory<CartFeignClient> {

    @Override
    public CartFeignClient create(Throwable cause) {
        log.error("调用购物车服务远程接口限流降级，异常信息：{}", cause.getMessage());
        CartDTO cartDTO = new CartDTO();
        cartDTO.setId("0");
        return new CartFeignClient() {
            @Override
            public Result removeCart( List<String> ids) {
                return Result.success();
            }
        };
    }
}
