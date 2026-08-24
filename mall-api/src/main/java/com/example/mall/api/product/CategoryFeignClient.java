package com.example.mall.api.product;

import com.example.mall.api.product.dto.CategoryDTO;
import com.example.mall.api.product.factory.CategoryFallbackFactory;
import com.example.mall.common.util.vo.Result;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

import java.util.List;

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
        contextId="category-feign",
        fallbackFactory = CategoryFallbackFactory.class
)
public interface CategoryFeignClient {
    @GetMapping("/category/listLevelOne")
    Result <List<CategoryDTO>>listLevelOne();
    @GetMapping("/category/getOnChildren")
    Result<CategoryDTO>  getOnChildren(
            @RequestParam("parentId")Integer parentId,
            @RequestParam("name")String name
    );
    @GetMapping("/category/listChildren/{parentId}")
    Result< List<CategoryDTO>>listChildren(@PathVariable("parentId") Integer parentId);
    @PostMapping("/category/save")
    // @RequestBody:表示接收json数据，并将json数据转换成对象
      boolean save(@RequestBody CategoryDTO category);
    @GetMapping("/category/listAll")
     Result<List<CategoryDTO> >listAll();
}
