package com.example.mall.product.service.impl;

import com.baomidou.mybatisplus.extension.conditions.query.LambdaQueryChainWrapper;
import com.example.mall.product.domain.entity.SaleAttributeValue;
import com.example.mall.product.mapper.SaleAttributeValueMapper;
import com.example.mall.product.service.ISaleAttributeValueService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * <p>
 *  服务实现类
 * </p>
 *
 * @author lee
 * @since 2026-06-11
 */
@Service
public class SaleAttributeValueServiceImpl extends ServiceImpl<SaleAttributeValueMapper, SaleAttributeValue> implements ISaleAttributeValueService {
    @Override
    public Map<String, List<String>> listBySpuId(Long spuId) {
        // 创建条件构造器
        LambdaQueryChainWrapper<SaleAttributeValue> query = new LambdaQueryChainWrapper<>(baseMapper);
        // 1. 获取属性名称
        List<SaleAttributeValue> attributeNames = query.eq(SaleAttributeValue::getSpuId, spuId).list();
        // 2. 创建属性名称 -> 属性值列表的映射
        Map<String, List<String>> attrMap = buildAttrMap(attributeNames);
        return attrMap;
    }

    /** 创建属性名称 -> 属性值列表的映射，比较SPUID和销售属性ID ,封装成Map<属性名，属性值>*/
    private Map<String,List<String>> buildAttrMap(List<SaleAttributeValue> attributeNames) {
        return attributeNames.stream()
                // 按属性名称分组
                // groupingBy对流元素按照指定分类 key 分组，最终返回 Map<分类Key, 分组后的元素集合>
                .collect(Collectors.groupingBy(
                        SaleAttributeValue::getSaleAttrName, // key:属性名称
                        // value:属性值列表
                        // collectingAndThen对流元素进行转换,先使用一个收集器收集数据，收集完成后再执行一步后置转换操作。
                        Collectors.collectingAndThen( // 将属性值列mapping表转换为ArrayList
                                // 提取值名称并去重,Set集合去重，
                                // mapping提取流中每一个元素，再把转换后的结果交给下游收集器处理。
                                Collectors.mapping(SaleAttributeValue::getSaleAttrValueName, Collectors.toSet()),
                                ArrayList::new
                        )
                ));
    }
}
