package com.example.mall.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.example.mall.api.product.dto.CategoryDTO;
import com.example.mall.api.product.dto.ProductQueryDTO;
import com.example.mall.api.user.dto.ShippingAddressDTO;
import com.example.mall.service.IFeignService;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * TODO
 *
 * @version 1.0
 * @Author lee
 * @Since 1.0
 * @date 2026/7/17
 */

@RestController
@RequestMapping("/feign")
public class FeignController {
    @Autowired
    private IFeignService feignService;

    @GetMapping("/listAddressByUserId/{userId}")
    public List<ShippingAddressDTO> listAddressByUserId(@PathVariable String userId) {
        return feignService.listAddressByUserId(userId);
    }

    @GetMapping("/listLevelOne")
    public List<CategoryDTO> listLevelOne() {
        return feignService.listLevelOne();
    }

    @GetMapping("/listChildren/{parentId}")
    public List<CategoryDTO> listChildren(@PathVariable Integer parentId) {
        return feignService.listChildren(parentId);
    }

    @GetMapping("/page")
    public IPage<ProductQueryDTO> page(ProductQueryDTO queryDTO) {
        return feignService.page(queryDTO);
    }
}