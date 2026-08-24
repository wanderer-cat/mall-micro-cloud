package com.example.mall.api.product.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.io.Serializable;

@Data
public class ProductQueryDTO implements Serializable {
    private static final long serialVersionUID = 1L;
    /** 商品名称：模糊查询 */
    @Schema(description = "商品名称：模糊查询")
    private String productName;

    /** 三级分类：一级、二级、三级类目ID */
    @Schema(description = "一级类目id")
    private Integer FirstCategoryId;
    @Schema(description = "二级类目id")
    private Integer SecondCategoryId;
    @Schema(description = "三级类目id")
    private Integer ThirdCategoryId;
    /** 品牌ID */
    @Schema(description = "品牌ID")
    private Long brandId;
    /** 价格区间 */
    @Schema(description = "最小价格")
    private Double minPrice;
    @Schema(description = "最大价格")
    private Double maxPrice;
    /** 分页 */
    @Schema(description = "当前页")
    private Long pageNum = 1L;
    @Schema(description = "每页数量")
    private Long pageSize = 10L;
}
