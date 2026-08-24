package com.example.mall.search.service.impl;

import com.alibaba.fastjson2.JSON;
import com.alibaba.fastjson2.JSONArray;
import com.alibaba.fastjson2.JSONObject;
import com.example.mall.api.aisearch.AiPythonFeignClient;
import com.example.mall.api.aisearch.dto.ProductRecommendDTO;
import com.example.mall.api.aisearch.dto.SearchConditionDTO;
import com.example.mall.api.product.dto.ProductDTO;
import com.example.mall.common.exception.BusinessException;
import com.example.mall.common.util.CamelCastUtils;
import com.example.mall.common.util.vo.Result;
import com.example.mall.search.service.IAiSearchService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

/**
 * TODO
 *
 * @version 1.0
 * @Author lee
 * @Since 1.0
 * @date 2026/8/22
 */
@Service
public class AiSearchSeriveImpl implements IAiSearchService {
    @Autowired
    private AiPythonFeignClient aiPythonFeignClient;

    /**
     * 智能搜索，调用Python AI服务获取商品推荐数据
     * @param query 用户输入的自然语言搜索查询
     * @param threadId 会话标识，维护AI对话上下文
     * @return 商品推荐结果DTO，封装商品列表等信息
     */
    @Override
    public ProductRecommendDTO recommend(String query, String threadId) {
        // 通过OpenFeign远程调用Python AI智能搜索服务
        Result resp = aiPythonFeignClient.recommend(query, threadId);
        // 判断AI服务业务状态码，非200抛出业务异常
        if (resp.getCode() != 200) {
            throw new BusinessException(80001,"AI服务返回异常:"+resp.getMsg());
        }

        // 将AI返回的data数据转为JSON对象
        JSONObject recommendJson = JSONObject.parseObject(JSON.toJSONString(resp.getData()));
        // 提取商品列表数组
        JSONArray productListJson = JSONArray.parseArray(JSON.toJSONString(recommendJson.get("product_list")));
        List<ProductDTO> productList = new ArrayList<>();
        // 遍历商品数组，转换为业务ProductDTO对象
        for(Object obj : productListJson){
            JSONObject productJson = JSONObject.parseObject(JSON.toJSONString(obj));
            ProductDTO productDTO = CamelCastUtils.jsonToObject(productJson, ProductDTO.class);
            productList.add(productDTO);
        }
        // 将返回数据转换为推荐DTO，并手动设置转换完成的商品列表
        ProductRecommendDTO productRecommendDTO = CamelCastUtils.jsonToObject(recommendJson, ProductRecommendDTO.class);
        productRecommendDTO.setProductList(productList);

        return productRecommendDTO;
    }

    /**
     * 智能条件拆解，调用Python AI将自然语言解析为结构化搜索条件
     * @param query 用户原始自然语言查询语句
     * @return 结构化搜索条件DTO，包含价格、品牌、分类等筛选条件
     */
    @Override
    public SearchConditionDTO extract(String query) {
        // OpenFeign远程调用Python AI条件解析接口
        Result resp = aiPythonFeignClient.extract(query);
        // AI服务业务码非200，抛出自定义业务异常
        if (resp.getCode() != 200) {
            throw new BusinessException(80001,"AI服务返回异常:"+resp.getMsg());
        }
        // 将AI返回data字段转为JSON对象
        JSONObject jsonObject = JSON.parseObject(JSON.toJSONString(resp.getData()));
        // JSON转换为结构化搜索条件DTO返回
        SearchConditionDTO searchConditionDTO = CamelCastUtils.jsonToObject(jsonObject, SearchConditionDTO.class);
        return searchConditionDTO;
    }
}
