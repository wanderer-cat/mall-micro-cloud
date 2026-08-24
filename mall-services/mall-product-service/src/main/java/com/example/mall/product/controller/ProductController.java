package com.example.mall.product.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.example.mall.api.product.dto.ProductQueryDTO;
import com.example.mall.common.util.vo.Result;
import com.example.mall.product.service.IProductService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Tag(name = "商品查询接口",description = "商品高级查询接口")
@RestController
@RequestMapping("/product")
public class ProductController {
    @Autowired
    private IProductService productService;
    @Operation(summary = "商品分页查询",description = "商品分页查询接口")
    @GetMapping("/page")
    public Result<IPage<ProductQueryDTO>> page(ProductQueryDTO queryDTO){

        return Result.success(productService.page(queryDTO));
    }
}
