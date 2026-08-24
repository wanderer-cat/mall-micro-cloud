package com.example.mall.product.mapper;

import com.example.mall.product.ProductServiceApplication;
import com.example.mall.product.domain.entity.Category;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
@SpringBootTest (classes = ProductServiceApplication.class)
public class CategoryMapperTest {
    @Autowired
    private CategoryMapper categoryMapper;

    @Test
    public void testInsert() {
        Category category = new Category();
        category.setName("笔记本");
        categoryMapper.insert(category);
    }

    @Test
    public void testDelete() {
        categoryMapper.deleteById(2034778113);
    }

    @Test
    public void testUpdate() {
        Category category = new Category();
        category.setId(2034778113);
        category.setName("笔记本");
        categoryMapper.updateById(category);
    }

    @Test
    public void testSelect() {
        Category category = categoryMapper.selectById(2);
        System.out.println(category);
    }
}