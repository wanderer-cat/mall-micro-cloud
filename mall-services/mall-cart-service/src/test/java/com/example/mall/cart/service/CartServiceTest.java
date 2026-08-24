package com.example.mall.cart.service;

import com.example.mall.api.cart.dto.CartCreateDTO;
import com.example.mall.api.cart.dto.CartDTO;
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
 * @date 2026/7/24
 */
@SpringBootTest
public class CartServiceTest {
    @Autowired
    private ICartService cartService;

    @Test
    public void addToCart() {
        CartCreateDTO cartDTO = new CartCreateDTO();
        cartDTO.setUserId("21");
        cartDTO.setSkuId("1");
        cartDTO.setSkuName("测试商品");
        cartDTO.setPrice(10.0);
        cartDTO.setImage("https://example.com/image.jpg");
        cartDTO.setQuantity(1);
        cartService.addToCart(cartDTO);
    }

    @Test
    public void addListToCart() {
        CartCreateDTO cartDTO1 = new CartCreateDTO();
        cartDTO1.setUserId("1");
        cartDTO1.setSkuId("2");
        cartDTO1.setSkuName("测试商品");
        cartDTO1.setPrice(10.0);
        cartDTO1.setImage("https://example.com/image.jpg");
        cartDTO1.setQuantity(1);
        CartCreateDTO cartDTO2 = new CartCreateDTO();
        cartDTO2.setUserId("1");
        cartDTO2.setSkuId("3");
        cartDTO2.setSkuName("测试商品2");
        cartDTO2.setPrice(20.0);
        cartDTO2.setImage("https://example.com/image2.jpg");
        cartDTO2.setQuantity(1);
        cartService.addToCart(List.of(cartDTO1, cartDTO2));

    }
}
