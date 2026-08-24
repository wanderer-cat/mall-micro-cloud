package com.example.mall.seckill.service;

import com.example.mall.api.seckill.dto.SeckillGoodsDTO;
import com.example.mall.api.seckill.dto.SeckillGoodsUpdateDTO;
import com.example.mall.seckill.domain.entity.SeckillGoods;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;

/**
 * <p>
 *  服务类
 * </p>
 *
 * @author lee
 * @since 2026-08-17
 */
public interface ISeckillGoodsService extends IService<SeckillGoods> {
    /**
     * 按活动id查询
     */
    List<SeckillGoodsDTO> listByActivityId(Integer activityId);
    /**
     * 按活动id删除
     */
    Boolean removeByActivityId(Integer activityId);
    /**
     * 按活动id修改
     */
    Boolean updateByActivityId(SeckillGoodsUpdateDTO seckillGoods);
}
