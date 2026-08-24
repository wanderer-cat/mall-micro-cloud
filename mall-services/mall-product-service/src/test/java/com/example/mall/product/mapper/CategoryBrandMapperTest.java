package com.example.mall.product.mapper;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.example.mall.product.ProductServiceApplication;
import com.example.mall.product.domain.entity.CategoryBrand;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

@SpringBootTest(classes = ProductServiceApplication.class)
public class CategoryBrandMapperTest {
    @Autowired
    private CategoryBrandMapper categoryBrandMapper;

    @Test
    public void testInsert() {
        CategoryBrand categoryBrand = new CategoryBrand();
        categoryBrand.setCategoryId(1);
        categoryBrand.setBrandId(1);
        categoryBrandMapper.insert(categoryBrand);
    }
    @Test
    public void testDelete() {
        LambdaQueryWrapper<CategoryBrand> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(CategoryBrand::getCategoryId,1);
        categoryBrandMapper.delete(queryWrapper);
    }
    @Test
    public void testUpdate() {
        CategoryBrand categoryBrand = new CategoryBrand();
        categoryBrand.setCategoryId(1);
        categoryBrand.setBrandId(1);
        categoryBrandMapper.updateById(categoryBrand);
}
@ Test
    public void testSelect() {
        LambdaQueryWrapper<CategoryBrand> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(CategoryBrand::getCategoryId,61);
        List<CategoryBrand> categoryBrand = categoryBrandMapper.selectList(queryWrapper);
        System.out.println(categoryBrand);
}
}


