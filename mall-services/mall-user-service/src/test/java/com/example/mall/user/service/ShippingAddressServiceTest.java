package com.example.mall.user.service;

import com.baomidou.mybatisplus.extension.conditions.query.LambdaQueryChainWrapper;
import com.example.mall.user.domain.entity.ShippingAddress;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

/**
 * TODO
 *
 * @version 1.0
 * @Author lee
 * @Since 1.0
 * @date 2026/7/11
 */
@SpringBootTest
public class ShippingAddressServiceTest {
    @Autowired
    private IShippingAddressService shippingAddressService;

    @Test
    public void testSave() {
        ShippingAddress shippingAddress = new ShippingAddress();
        shippingAddress.setUserId("1");
        shippingAddress.setName("lee");
        shippingAddress.setPhoneNumber("12345678901");
        shippingAddress.setDefaultStatus(1);
        shippingAddress.setProvince("北京");
        shippingAddress.setCity("北京");
        shippingAddress.setRegion("北京");
        shippingAddress.setDetailAddress("北京大道");
        shippingAddressService.save(shippingAddress);

    }

    @Test
    public void testByUserId() {
        LambdaQueryChainWrapper<ShippingAddress> queryChainWrapper
                = new LambdaQueryChainWrapper<>(shippingAddressService.getBaseMapper());
        List<ShippingAddress> list = queryChainWrapper
                .eq(ShippingAddress::getUserId, "1")
                .list();
        System.out.println(list);
    }
}