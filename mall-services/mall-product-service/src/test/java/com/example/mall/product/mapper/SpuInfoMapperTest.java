package com.example.mall.product.mapper;

import com.example.mall.product.ProductServiceApplication;
import com.example.mall.product.domain.entity.SpuInfo;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest(classes = ProductServiceApplication.class)
public class SpuInfoMapperTest {
    @Autowired
    private SpuInfoMapper spuInfoMapper;
    @Test
    public void testSelect() {
        System.out.println(spuInfoMapper.selectById(1));
    }
    @Test
    public void testInsert() {
        SpuInfo spuInfo = new SpuInfo();
        spuInfo.setSpuName("荣耀");
        spuInfo.setDescription("测试商品");
        spuInfoMapper.insert(spuInfo);
    }
    @Test
    public void testUpdate() {
        SpuInfo spuInfo = new SpuInfo();
        spuInfo.setSpuName("荣耀90");
        spuInfoMapper.updateById(spuInfo);
    }
    @Test
    public void testDelete() {
        spuInfoMapper.deleteById(1);
    }

}
