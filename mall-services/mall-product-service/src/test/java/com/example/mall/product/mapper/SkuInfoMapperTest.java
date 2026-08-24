package com.example.mall.product.mapper;

import com.example.mall.product.ProductServiceApplication;
import com.example.mall.product.domain.entity.SkuInfo;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

@SpringBootTest(classes = ProductServiceApplication.class)//
public class SkuInfoMapperTest {
    @Autowired
    private SkuInfoMapper skuInfoMapper;
    @Test
    public void testInsert() {
        SkuInfo skuInfo = new SkuInfo();
        skuInfo.setSpuId(1L);
        skuInfo.setPrice(100.0);
        skuInfo.setSkuName("测试商品");
        skuInfoMapper.insert(skuInfo);
    }
    @Test
    public void testDelete() {
        skuInfoMapper.deleteById(2065003916604997634L);
        skuInfoMapper.deleteById(2065004266560954370L);
    }
    @Test
    public void testUpdate() {
        SkuInfo skuInfo = new SkuInfo();
        skuInfo.setId(2065003916604997634L);
        skuInfo.setPrice(200.0);
        skuInfoMapper.updateById(skuInfo);
    }
    @Test
    public void testSelect() {
        SkuInfo skuInfo = skuInfoMapper.selectById(2065003916604997634L);
        System.out.println(skuInfo);
    }
    @Test
    public void testSelectAll() {
         List<SkuInfo> skuInfos=skuInfoMapper.selectList(null);
         skuInfos.stream().forEach(System.out::println);
        }
        @Test
    public void testSelectByIds() {
        List<Long> ids=List.of(10L,11L);
        List<SkuInfo> skuInfos=skuInfoMapper.selectByIds(ids);
    }
    @Test
    public void deleteBatch() {
        List<Long> ids=List.of(10L,11L);
        skuInfoMapper.deleteByIds(ids);
    }
}

