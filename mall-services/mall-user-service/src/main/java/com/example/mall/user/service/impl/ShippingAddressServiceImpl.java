package com.example.mall.user.service.impl;

import com.baomidou.mybatisplus.extension.conditions.query.LambdaQueryChainWrapper;
import com.baomidou.mybatisplus.extension.conditions.update.LambdaUpdateChainWrapper;
import com.example.mall.api.user.dto.ShippingAddressDTO;
import com.example.mall.common.constant.DefaultStatusEnum;
import com.example.mall.common.util.JsonUtils;
import com.example.mall.user.domain.entity.ShippingAddress;
import com.example.mall.user.mapper.ShippingAddressMapper;
import com.example.mall.user.service.IShippingAddressService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * <p>
 * 用户收货地址表 服务实现类
 * </p>
 *
 * @author lee
 * @since 2026-07-08
 */
@Service
public class ShippingAddressServiceImpl extends ServiceImpl<ShippingAddressMapper, ShippingAddress> implements IShippingAddressService {

    @Override
    public List<ShippingAddressDTO> listByUserId(String userId) {
        LambdaQueryChainWrapper<ShippingAddress> query =
                new LambdaQueryChainWrapper<>(this.baseMapper);
        List<ShippingAddress>list = query
                .eq(ShippingAddress::getUserId, userId)
                .orderByDesc(ShippingAddress::getDefaultStatus)
                .list();
        List<ShippingAddressDTO> listDTO= JsonUtils.toList(list, ShippingAddressDTO.class);
        return listDTO;
    }
    /**
     * 重写添加或修改用户地址的方法
     */
    @Override
    public boolean saveOrUpdate(ShippingAddress entity) {
        // 修改默认地址
        if (entity.getDefaultStatus().equals(DefaultStatusEnum.DEFAULT.getCode())) {
            // 创建条件构造器
            LambdaUpdateChainWrapper<ShippingAddress> updateChainWrapper =
                    new LambdaUpdateChainWrapper(baseMapper);
            // 清除默认地址
            updateChainWrapper.eq(ShippingAddress::getUserId, entity.getUserId())
                    .set(ShippingAddress::getDefaultStatus, DefaultStatusEnum.NOT_DEFAULT.getCode())
                    .update();
        }
        return super.saveOrUpdate(entity);
    }
}
