package com.example.mall.api.aisearch.dto;

import com.example.mall.api.product.dto.ProductDTO;
import lombok.Data;

import java.util.List;

/**
 * TODO
 *
 * @version 1.0
 * @Author lee
 * @Since 1.0
 * @date 2026/8/22
 */
@Data
public class ProductRecommendDTO {
    private String summary;
    private List<ProductDTO> productList;
    private List<String> reason;
}
