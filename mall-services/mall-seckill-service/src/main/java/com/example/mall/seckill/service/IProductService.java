package com.example.mall.seckill.service;

import com.example.mall.api.seckill.dto.SeckillGoodsDTO;
import com.example.mall.api.seckill.dto.StockDeductDTO;

import java.util.List;

/**
 * TODO
 *
 * @version 1.0
 * @Author lee
 * @Since 1.0
 * @date 2026/8/18
 */
public interface IProductService {
    /**
     * 获取今天的秒杀商品
     */
    List<SeckillGoodsDTO> listTodaySeckillGoods();
    /**
     * 创建秒杀商品详情静态页
     */
    void generateHtml() throws Exception;
    /**
     * 将商品库存写入缓存
     */
    void loadStockCache();

    void decreaseStock(StockDeductDTO stockDeductDTO);
}
