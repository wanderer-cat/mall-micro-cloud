package com.example.mall.es.service;

import com.example.mall.api.product.dto.SkuInfoDTO;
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
 * @date 2026/8/12
 */
@SpringBootTest
public class SkuInfoServiceTest {
    @Autowired
    private ISkuInfoService skuInfoService;
    @Test
    public void findByCategoryId(){
        List<SkuInfoDTO> skuInfoDTOS = skuInfoService.findByCategoryId(61L);
        System.out.println(skuInfoDTOS);
    }
    @Test
    public void findByPriceBetween(){
        List<SkuInfoDTO> skuInfoDTOS = skuInfoService.findByPriceBetween(1000.0,5000.0);
        System.out.println(skuInfoDTOS);
    }
}