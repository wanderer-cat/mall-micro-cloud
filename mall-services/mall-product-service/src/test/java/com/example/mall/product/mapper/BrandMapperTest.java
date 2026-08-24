package com.example.mall.product.mapper;

import com.example.mall.product.ProductServiceApplication;
import com.example.mall.product.domain.entity.Brand;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

@SpringBootTest(classes = ProductServiceApplication.class)
public class BrandMapperTest {
    @Autowired
    private BrandMapper brandMapper;

    @Test
    public void testInsert() {
        Brand brand = new Brand();
        brand.setName("测试品牌");
        brand.setLogo("https://www.baidu.com");
        brand.setImage("https://www.baidu.com");
        brand.setInitial("C");
        brandMapper.insert(brand);
    }

    @Test
    public void testDelete() {
        brandMapper.deleteById(-221745151L);
    }

    @Test
    public void testUpdate() {
        Brand brand = new Brand();
        brand.setId(1);
        brand.setName("测试品牌");
        brand.setSort(400);
        brandMapper.updateById(brand);
    }
    @Test
    public void testSelect() {
        Brand brand = brandMapper.selectById(1);
        System.out.println(brand);
    }
    @Test
    public void testSelectAll() {
        List<Brand> brands = brandMapper.selectList(null);
        brands.stream().forEach(System.out::println);
    }
    @Test
    public void testSelectByIds() {
        List<Long> ids=List.of(10L,11L);
        List<Brand> brands = brandMapper.selectByIds(ids);
        brands.stream().forEach(System.out::println);

    }
    @Test
    public void deleteBatch() {
        List<Long> ids=List.of(10L,11L);
        brandMapper.deleteByIds(ids);
    }
}