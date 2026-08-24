package com.example.mall.api.product;

import com.example.mall.api.product.dto.SkuInfoDTO;
import com.example.mall.api.product.factory.SkuInfoFallbackFactory;
import com.example.mall.common.util.vo.Result;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;
import java.util.Map;

/**
 * TODO
 *
 * @version 1.0
 * @Author lee
 * @Since 1.0
 * @date 2026/7/26
 */
@FeignClient(name = "mall-product-service",
        contextId = "skuInfo-feign",
        fallback = SkuInfoFallbackFactory.class
)

public interface SkuInfoFeignClient {
    @PutMapping("/skuInfo/deductStock")
    Result deductStock(@RequestBody Map<Long, Integer> deductMap);

    @GetMapping( "/skuInfo/listAll")
    public Result<List<SkuInfoDTO>> listAll();
}