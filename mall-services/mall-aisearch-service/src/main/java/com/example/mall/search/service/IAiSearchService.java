package com.example.mall.search.service;

import com.example.mall.api.aisearch.dto.ProductRecommendDTO;
import com.example.mall.api.aisearch.dto.SearchConditionDTO;

/**
 * TODO
 *
 * @version 1.0
 * @Author lee
 * @Since 1.0
 * @date 2026/8/22
 */
public interface IAiSearchService {
    /**
     * 智能搜索
     * @param query
     * @param threadId
     * @return
     */
    ProductRecommendDTO recommend(String query, String threadId);
    /**
     * 智能拆解
     * @param query
     * @return
     */
    SearchConditionDTO extract(String query);
}
