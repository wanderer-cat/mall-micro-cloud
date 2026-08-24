package com.example.mall.product.mapper;

import com.example.mall.product.ProductServiceApplication;
import com.example.mall.product.domain.entity.SaleAttribute;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest(classes = ProductServiceApplication.class)
public class SaleAttributeMapperTest {
    @Autowired
    private SaleAttributeMapper saleAttributeMapper;
    @Test
    public void testInsert() {
        SaleAttribute saleAttribute = new SaleAttribute();
        saleAttribute.setSpuId(17L);
        saleAttribute.setBaseSaleAttrId(1L);
        saleAttribute.setSaleAttrName("测试属性");
        saleAttributeMapper.insert(saleAttribute);
    }
    @Test
    public void testDelete() {
        saleAttributeMapper.deleteById(2065250444762423298L);
}
@ Test
    public void testUpdate() {
        SaleAttribute saleAttribute = new SaleAttribute();
        saleAttribute.setId(2065250444762423298L);
        saleAttribute.setSaleAttrName("测试属性");
        saleAttributeMapper.updateById(saleAttribute);
    }
    @Test
    public void testSelect() {
        SaleAttribute saleAttribute = saleAttributeMapper.selectById(1L);
        System.out.println(saleAttribute);
    }
}
