package com.example.mall.api.product.factory;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.mall.api.product.ProductOpenfeignClient;
import com.example.mall.api.product.dto.ProductQueryDTO;
import com.example.mall.common.util.vo.Result;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cloud.openfeign.FallbackFactory;
import org.springframework.stereotype.Component;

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
public class ProductFallbackFactory implements FallbackFactory<ProductOpenfeignClient> {

    @Override
    public ProductOpenfeignClient create(Throwable cause) {
        log.error("调用商品服务远程接口限流降级，异常信息：{}", cause.getMessage());
        // 创建兜底数据
        ProductQueryDTO ProductQueryDTO = new ProductQueryDTO();
        ProductQueryDTO.setProductName("未知商品");
        return new ProductOpenfeignClient() {
            @Override
            public Result<IPage<ProductQueryDTO>> page(ProductQueryDTO queryDTO) {
                log.warn("限流降级");
                IPage<ProductQueryDTO> emptyPage = new Page<>(1, 10);
                return Result.success(emptyPage);
            }
        };
    }
}