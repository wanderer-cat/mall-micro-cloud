package com.example.mall.search.controller;

import com.example.mall.api.aisearch.dto.ProductRecommendDTO;
import com.example.mall.api.aisearch.dto.SearchConditionDTO;
import com.example.mall.common.util.vo.Result;
import com.example.mall.search.service.IAiSearchService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * TODO
 *
 * @version 1.0
 * @Author lee
 * @Since 1.0
 * @date 2026/8/22
 */
@RestController
@RequestMapping("/search")
@RequiredArgsConstructor
public class AiSearchController {
    @Autowired
    private IAiSearchService aiSearchService;

    @GetMapping("/recommend")
    public Result<ProductRecommendDTO> recommend(String query, String threadId){
        ProductRecommendDTO dto = aiSearchService.recommend(query, threadId);
        return Result.success(dto);
    }
    @GetMapping("/extract")
    public Result<SearchConditionDTO> extract(String query){
        SearchConditionDTO dto = aiSearchService.extract(query);
        return Result.success(dto);
    }
}
