package com.example.mall.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.example.mall.api.product.dto.CategoryDTO;
import com.example.mall.api.product.dto.ProductQueryDTO;
import com.example.mall.api.user.dto.ShippingAddressDTO;
import com.example.mall.common.util.vo.Result;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

/**
 * TODO
 *
 * @version 1.0
 * @Author lee
 * @Since 1.0
 * @date 2026/7/17
 */
public interface IFeignService {
    /**
     * 根据用户ID获取用户收货地址
     */
    List<ShippingAddressDTO> listAddressByUserId(String userId);
    //获取所有一级类别
    List<CategoryDTO> listLevelOne();
   //获取子级目录
    List<CategoryDTO> listChildren(Integer parentId);
    //商品分页查询
   IPage<ProductQueryDTO>page(ProductQueryDTO queryDTO);
}
