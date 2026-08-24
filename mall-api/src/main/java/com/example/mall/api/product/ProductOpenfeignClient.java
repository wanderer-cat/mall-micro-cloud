package com.example.mall.api.product;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.example.mall.api.product.dto.ProductQueryDTO;
import com.example.mall.api.product.factory.ProductFallbackFactory;
import com.example.mall.common.util.vo.Result;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.cloud.openfeign.SpringQueryMap;
import org.springframework.web.bind.annotation.GetMapping;

/**
 * TODO
 *
 * @version 1.0
 * @Author lee
 * @Since 1.0
 * @date 2026/7/17
 */
@FeignClient(
        name = "mall-product-service",
        contextId = "product-feign",
        fallbackFactory = ProductFallbackFactory.class

)
public interface ProductOpenfeignClient {
    @GetMapping("/product/page")
    Result <IPage<ProductQueryDTO>> page(@SpringQueryMap ProductQueryDTO queryDTO);
}
