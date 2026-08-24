package com.example.mall.order.service.impl;

import com.baomidou.mybatisplus.extension.conditions.query.LambdaQueryChainWrapper;
import com.baomidou.mybatisplus.extension.conditions.update.LambdaUpdateChainWrapper;
import com.example.mall.api.order.dto.OrderItemsDTO;
import com.example.mall.common.util.JsonUtils;
import com.example.mall.order.domain.entity.OrderItems;
import com.example.mall.order.mapper.OrderItemsMapper;
import com.example.mall.order.service.IOrderItemsService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import io.swagger.v3.core.util.Json;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * <p>
 * 订单中所包含的商品 服务实现类
 * </p>
 *
 * @author lee
 * @since 2026-07-26
 */
@Service
public class OrderItemsServiceImpl extends ServiceImpl<OrderItemsMapper, OrderItems> implements IOrderItemsService {

    @Override
    public List<OrderItemsDTO> listByOrderId(Long orderId) {
        //创建条件构造器
        LambdaQueryChainWrapper<OrderItems> queryChainWrapper = new LambdaQueryChainWrapper<>(this.baseMapper);
        List<OrderItems>list=queryChainWrapper
                .eq(OrderItems::getOrderId,orderId)
                .select(OrderItems::getSkuName,OrderItems::getImage,
                        OrderItems::getPrice,OrderItems::getQuantity)
                .list();
        return JsonUtils.toList(list, OrderItemsDTO.class);
    }


        @Override
        public void removeByOrderId(Long orderId) {
            LambdaUpdateChainWrapper<OrderItems> updateChainWrapper =
                    new LambdaUpdateChainWrapper<>(baseMapper);
            updateChainWrapper.eq(OrderItems::getOrderId,orderId).remove();
        }
    }

