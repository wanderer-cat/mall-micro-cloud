package com.example.mall.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.example.mall.api.product.CategoryFeignClient;
import com.example.mall.api.product.ProductOpenfeignClient;
import com.example.mall.api.product.dto.CategoryDTO;
import com.example.mall.api.product.dto.ProductQueryDTO;
import com.example.mall.api.user.ShippingAddressFeignClient;
import com.example.mall.api.user.dto.ShippingAddressDTO;
import com.example.mall.common.constant.ResultCodeEnum;
import com.example.mall.common.exception.BusinessException;
import com.example.mall.common.util.JsonUtils;
import com.example.mall.common.util.vo.Result;
import com.example.mall.service.IFeignService;
import com.example.mall.service.IProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * TODO
 *
 * @version 1.0
 * @Author lee
 * @Since 1.0
 * @date 2026/7/17
 */
@Service
public class FeignServiceImpl implements IFeignService {
    @Autowired
    private ShippingAddressFeignClient shippingAddressFeignClient;
    @Autowired
    private CategoryFeignClient categoryFeignClient;
    @Autowired
    private ProductOpenfeignClient productOpenfeignClient;
    @Override
    public List<ShippingAddressDTO> listAddressByUserId(String userId) {
       Result<List<ShippingAddressDTO>> result = shippingAddressFeignClient.listById(userId);
        // 如果获取结果不成功，则抛出异常
        if (!result.getCode().equals(ResultCodeEnum.SUCCESS.getCode())) {
            throw new BusinessException(result.getCode(), result.getMsg());
        }
        return result.getData();
    }

    @Override
    public List<CategoryDTO> listLevelOne() {
        Result<List<CategoryDTO>> listResult=categoryFeignClient.listLevelOne();
        if (!ResultCodeEnum.SUCCESS.getCode().equals(listResult.getCode())){
            throw new BusinessException(listResult.getCode(),listResult.getMsg());
        }
        return listResult.getData();
    }

    @Override
    public List<CategoryDTO> listChildren(Integer parentId) {
        Result<List<CategoryDTO>> listResult=categoryFeignClient.listChildren(parentId);
        if (!ResultCodeEnum.SUCCESS.getCode().equals(listResult.getCode())){
            throw new BusinessException(listResult.getCode(),listResult.getMsg());
        }
        return listResult.getData();
    }

    @Override
    public IPage<ProductQueryDTO> page(ProductQueryDTO queryDTO) {
        Result<IPage<ProductQueryDTO>> listResult= productOpenfeignClient.page(queryDTO);
        if (!ResultCodeEnum.SUCCESS.getCode().equals(listResult.getCode())){
            throw new BusinessException(listResult.getCode(),listResult.getMsg());
        }
        return listResult.getData();
    }
}