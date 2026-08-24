package com.example.mall.api.user.factory;

import com.example.mall.api.user.ShippingAddressFeignClient;
import com.example.mall.api.user.dto.ShippingAddressDTO;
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
 * @date 2026/7/22
 */
@Slf4j
@Component
public class ShippingAddressFallbackFactory implements FallbackFactory<ShippingAddressFeignClient> {

    @Override
    public ShippingAddressFeignClient create(Throwable cause) {
        log.error("调用用户服务远程接口限流降级，异常信息：{}", cause.getMessage());
        ShippingAddressDTO shippingAddressDTO = new ShippingAddressDTO();
        shippingAddressDTO.setName("未知收货地址");
        return new ShippingAddressFeignClient() {
            @Override
            public Result<List<ShippingAddressDTO>> listById(String userId) {
                return Result.success(List.of(shippingAddressDTO));

            }

            @Override
            public boolean saveOrUpdate(ShippingAddressDTO shippingAddress) {

                return false;
            }

            ;
        };
    }
}
