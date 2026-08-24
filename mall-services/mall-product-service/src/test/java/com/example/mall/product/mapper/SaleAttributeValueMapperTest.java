package com.example.mall.product.mapper;

import com.example.mall.product.ProductServiceApplication;
import com.example.mall.product.domain.entity.SaleAttributeValue;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest(classes = ProductServiceApplication.class)
public class SaleAttributeValueMapperTest {
    @Autowired
    private SaleAttributeValueMapper saleAttributeValueMapper;

    @Test
    public void testInsert() {
        SaleAttributeValue saleAttributeValue = new SaleAttributeValue();
        saleAttributeValue.setSpuId(7L);
        saleAttributeValue.setSaleAttrValueName("测试");
        saleAttributeValueMapper.insert(saleAttributeValue);
    }
@ Test
public void testUpdate() {
        SaleAttributeValue saleAttributeValue = new SaleAttributeValue();
        saleAttributeValue.setId(2065252465661980673L);
        saleAttributeValue.setSaleAttrValueName("红色");
        saleAttributeValueMapper.updateById(saleAttributeValue);}
@ Test
public void testSelect() {
        SaleAttributeValue saleAttributeValue = saleAttributeValueMapper.selectById(2065252465661980673L);
        System.out.println(saleAttributeValue);
    }
    @Test
    public void testDelete() {
        saleAttributeValueMapper.deleteById(2065252465661980673L);
    }
}
