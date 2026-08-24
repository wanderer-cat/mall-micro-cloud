package com.example.mall.product.controller;

import com.example.mall.api.product.dto.CategoryDTO;
import com.example.mall.product.domain.entity.Category;
import com.example.mall.product.service.ICategoryService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.example.mall.common.util.vo.Result;
import java.io.Serializable;
import java.util.List;

/**
 * <p>
 * 商品类目 前端控制器
 * </p>
 *
 * @author lee
 * @since 2026-06-11
 */
@Tag(name = "类别模块", description = "类别增删改查接口")
@RestController
@RequestMapping("/category")
public class CategoryController {
@Autowired private ICategoryService categoryService;
@GetMapping("/listLevelOne")
@Operation(summary = "查询所有一级分类")
public List<CategoryDTO>listLevelOne(){
    return categoryService.listLevelOne();
}
@Operation(summary = "获取子级类目",description = "获取子级类目接口",
parameters = {
        @Parameter(name = "parentId", description = "父级类目ID", example = "2")
}
)
    @GetMapping("/listChildren/{parentId}")
    public List<CategoryDTO>listChildren(@PathVariable Integer parentId){
    return categoryService.listChildren(parentId);
}
@Operation(summary = "获取同名子级类目",description = "获取同名子级类目接口",
parameters = {
        @Parameter(name = "parentId", description = "父级类目ID", example = "2"),
        @Parameter(name = "name", description = "类目名称", example = "手机通讯")
}
)
    @GetMapping("/getOnChildren")
    public CategoryDTO getOnChildren(
            @RequestParam(required =true)Integer parentId,
            @RequestParam(defaultValue = "手机通讯")String name
){
    List<CategoryDTO>categoryDTOS=categoryService.listChildren(parentId);
    return categoryDTOS.stream()
            .filter(categoryDTO ->categoryDTO.getName().equals(name))
            .findFirst()
            .orElse(null);
    }
    @Operation(summary = "添加类名",description = "添加类目接口")
    @PostMapping("/save")
    // @RequestBody:表示接收json数据，并将json数据转换成对象
    public  boolean save(@RequestBody Category category){
    return categoryService.save(category);
    }
    @Operation(summary = "获取所有类目",description = "获取所有类目接口")
    @GetMapping("/listAll")
    public List<CategoryDTO> listAll() {
        return categoryService.listAll();
    }
}
