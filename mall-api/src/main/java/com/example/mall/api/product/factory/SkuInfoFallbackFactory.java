package com.example.mall.api.product.factory;

import com.example.mall.api.product.SkuInfoFeignClient;
import com.example.mall.api.product.dto.ProductDTO;
import com.example.mall.api.product.dto.SkuInfoDTO;
import com.example.mall.common.util.vo.Result;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cloud.openfeign.FallbackFactory;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;

/**
 * TODO
 *
 * @version 1.0
 * @Author lee
 * @Since 1.0
 * @date 2026/7/28
 */
@Slf4j
@Component
public class SkuInfoFallbackFactory implements FallbackFactory<SkuInfoFeignClient> {

    @Override
    public SkuInfoFeignClient create(Throwable cause) {
        log.error("调用商品服务远程接口限流降级，异常信息：{}", cause.getMessage());
        // 创建兜底数据
        ProductDTO ProductDTO = new ProductDTO();
        ProductDTO.setSkuName("未知商品");
        return new SkuInfoFeignClient() {
            @Override
            public Result deductStock( Map<Long, Integer> deductMap){
                return Result.success();
            }

            @Override
            public Result<List<SkuInfoDTO>> listAll() {
                return Result.success();
            }
        };
    }
}
