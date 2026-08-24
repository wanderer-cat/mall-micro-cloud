package com.example.mall.api.aisearch.dto;

import lombok.Data;

/**
 * TODO
 *
 * @version 1.0
 * @Author lee
 * @Since 1.0
 * @date 2026/8/22
 */
@Data
public class SearchConditionDTO {
    private String keyword;
    private Double minPrice;
    private Double maxPrice;
}
