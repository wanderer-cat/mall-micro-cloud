package com.example.mall.order.service.impl;

import com.baomidou.mybatisplus.core.toolkit.IdWorker;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.mall.api.cart.CartFeignClient;
import com.example.mall.api.order.dto.OrderCreateDTO;
import com.example.mall.api.order.dto.OrderDTO;
import com.example.mall.api.order.dto.OrderItemsDTO;
import com.example.mall.api.order.dto.OrderQueryDTO;
import com.example.mall.api.pay.dto.PayCreateDTO;
import com.example.mall.api.product.SkuInfoFeignClient;
import com.example.mall.common.constant.ResultCodeEnum;
import com.example.mall.common.exception.BusinessException;
import com.example.mall.common.util.JsonUtils;
import com.example.mall.common.util.vo.Result;
import com.example.mall.order.domain.entity.OrderInfo;
import com.example.mall.order.domain.entity.OrderItems;
import com.example.mall.order.service.IMessageSendService;
import com.example.mall.order.service.IOrderInfoService;
import com.example.mall.order.service.IOrderItemsService;
import com.example.mall.order.service.IOrderService;
import io.seata.spring.annotation.GlobalTransactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * TODO
 *
 * @version 1.0
 * @Author lee
 * @Since 1.0
 * @date 2026/7/26
 */
@Service
//@Transactional
@GlobalTransactional
public class OrderServiceImpl implements IOrderService {
    @Autowired
    private IOrderInfoService orderInfoService;
    @Autowired
    private IOrderItemsService orderItemsService;
    @Autowired
    private SkuInfoFeignClient skuInfoFeignClient;
    @Autowired
    private IMessageSendService messageSendService;
    @Override
    public PayCreateDTO create(OrderCreateDTO orderCreateDTO) throws Exception {
        // 1. 分离数据
        // 1.1 订单数据
        OrderInfo orderInfo = JsonUtils.toObj(orderCreateDTO, OrderInfo.class);
        // 1.2 订单明细数据
        List<OrderItems> orderItemsList = JsonUtils.toList(orderCreateDTO.getOrderItemsList(), OrderItems.class);
        // 1.3 购物车ID集合
        List<String> cartIds = JsonUtils.toList(orderCreateDTO.getCartIds(), String.class);
        // 2. 保存订单
        // 2.1 生成订单编号（订单和订单明细编号一致）,基于雪花算法的分布式唯一ID
        String orderId = IdWorker.getIdStr();
        // 2.2 保存订单明细
        // 2.2.1 计算金额和合计金额
        double totalAmount = 0.0;
        for (OrderItems item : orderItemsList) {
            // 计算金额
            double amount = item.getPrice() * item.getQuantity();
            item.setAmount(amount); // 设置金额
            item.setOrderId(orderId); // 设置订单编号
            // 计算合计金额
            totalAmount += amount;
        }
        // 2.2.2 保存订单明细
        orderItemsService.saveBatch(orderItemsList);
        // 2.3 保存订单
        orderInfo.setOrderId(orderId); // 设置订单编号
        orderInfo.setTotalAmount(totalAmount); // 设置总金额
       // int x=10 / 0;
        orderInfoService.save(orderInfo);
        // 3. 库存扣减
        // 3.1 获取库存扣减数据
        Map<Long, Integer> deductMap = orderItemsList.stream().collect(
                Collectors.toMap(OrderItems::getSkuId, OrderItems::getQuantity)
        );
        // 3.2 批量扣减库存,订单服务向商品服务发送库存扣减的请求
        Result stockResult = skuInfoFeignClient.deductStock(deductMap);
        if (!stockResult.getCode().equals(ResultCodeEnum.SUCCESS.getCode())) {
            throw new BusinessException(stockResult.getCode(), stockResult.getMsg());
        }
        // 4. 删除购物车
       messageSendService.sendDeleteCartMsg(orderId,cartIds);
        // 5. 发送回查消息
        messageSendService.sendOrderCheckMsg(orderInfo.getUserId(), orderId);
        //返回创建订单的支付信息
        return createPayCreateDTO(orderId, orderItemsList);

    }
    @Override
    @Transactional(readOnly = true)
    public Page<OrderDTO> page(OrderQueryDTO query) {
    //获取用户的订单
        Page<OrderDTO> page = orderInfoService.page(query);
        List<OrderDTO> orderDTOList = page.getRecords();
        //获取订单明细
        List<OrderDTO> records = orderDTOList.stream().map(orderDTO -> {
            //获取订单明细列表
            List<OrderItemsDTO>orderItemsDTOList=
                    orderItemsService.listByOrderId(orderDTO.getOrderId());
            orderDTO.setOrderItemsList(orderItemsDTOList);
            return orderDTO;
        }).collect(Collectors.toList());
        //封装结果
        page.setRecords(records);
        return page;
    }

    @Override
    public void removeById(Long orderId) {
        //删除订单明细
        orderItemsService.removeByOrderId(orderId);
        //删除订单
        orderInfoService.removeById(orderId);
    }


    /**
     * 创建支付数据
     * @param orderId
     * @param orderItemsList
     * @return
     */
    private PayCreateDTO createPayCreateDTO(String orderId,List<OrderItems> orderItemsList) {
        PayCreateDTO payCreateDTO = new PayCreateDTO();
        payCreateDTO.setOrderId(orderId);
        StringBuffer body = new StringBuffer();
        double totalAmount = 0.0;
        for(OrderItems item : orderItemsList){
            body.append(item.getSkuName() + "\t" + item.getQuantity() + "\t" + item.getPrice() + "\n");
            totalAmount += item.getAmount();
        }
        payCreateDTO.setBody(body.toString());
        payCreateDTO.setSubject("PC订单支付");
        payCreateDTO.setTotalAmount(totalAmount);
        return payCreateDTO;
    }
}
