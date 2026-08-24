package com.example.mall.order.service.impl;

import com.baomidou.mybatisplus.extension.conditions.query.LambdaQueryChainWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.mall.api.order.dto.OrderDTO;
import com.example.mall.api.order.dto.OrderQueryDTO;
import com.example.mall.common.util.JsonUtils;
import com.example.mall.order.domain.entity.OrderInfo;
import com.example.mall.order.mapper.OrderInfoMapper;
import com.example.mall.order.service.IOrderInfoService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * <p>
 * 订单表 服务实现类
 * </p>
 *
 * @author lee
 * @since 2026-07-26
 */
@Service
public class OrderInfoServiceImpl extends ServiceImpl<OrderInfoMapper, OrderInfo> implements IOrderInfoService {

    @Override
    public Page<OrderDTO> page(OrderQueryDTO query) {
        //创建条件构造器
        LambdaQueryChainWrapper<OrderInfo> Wrapper =
                new LambdaQueryChainWrapper<>(this.baseMapper);
        //拼接条件
        //按用户id查询
        if(query.getUserId()!=null){
            Wrapper.eq(OrderInfo::getUserId,query.getUserId());
        }
        //按订单状态查询
        if(query.getStatus()!=null){
            Wrapper.eq(OrderInfo::getStatus,query.getStatus());
        } ;
        //分页查询
        Page page=new Page();
        if (query.getPageNum()!=null&&query.getPageSize()!=null){
            page.setCurrent(query.getPageNum());
            page.setSize(query.getPageSize());
        }
        //添加排序
        Wrapper.orderByDesc(OrderInfo::getCreateTime);
        //筛选字段
        Wrapper.select(OrderInfo::getOrderId,OrderInfo::getCreateTime,OrderInfo::getTotalAmount);
        //查询
        Page pageResult=Wrapper.page(page);
        //转换
        List<OrderDTO>orderDTOS= JsonUtils.toList(pageResult.getRecords(), OrderDTO.class);
        pageResult.setRecords(orderDTOS);
        return pageResult;
    }

    @Override
    public int getOrderStatus(String orderId) {
        //按订单编号查询
        OrderInfo orderInfo = this.getById(orderId);
        //如果存在，返回订单状态，否则返回0
        if(orderInfo!=null){
            return orderInfo.getStatus();
        }
        return 0;
    }
}
