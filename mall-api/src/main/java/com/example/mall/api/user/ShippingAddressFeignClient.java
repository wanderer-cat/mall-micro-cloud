package com.example.mall.api.user;

import com.example.mall.api.user.dto.ShippingAddressDTO;
import com.example.mall.api.user.factory.ShippingAddressFallbackFactory;
import com.example.mall.common.util.vo.Result;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

/**
 * TODO
 *
 * @version 1.0
 * @Author lee
 * @Since 1.0
 * @date 2026/7/17
 */
// 同一服务下多个Feign客户端，通过contextId解决冲突
@FeignClient(
        name = "mall-user-service",
        contextId = "shipping-address-feign",
        fallbackFactory = ShippingAddressFallbackFactory.class
)
public interface ShippingAddressFeignClient {
    /**
     * 根据用户ID获取用户收货地址
     */
    @GetMapping("/shippingAddress/{userId}")
    Result<List<ShippingAddressDTO>> listById(@PathVariable("userId") String userId);
    @PostMapping("/shippingAddress/saveOrUpdate")
     boolean saveOrUpdate(@RequestBody ShippingAddressDTO shippingAddress);
}
