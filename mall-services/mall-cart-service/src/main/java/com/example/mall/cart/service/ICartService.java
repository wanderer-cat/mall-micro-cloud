package com.example.mall.cart.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.mall.api.cart.dto.CartCreateDTO;
import com.example.mall.api.cart.dto.CartDTO;
import com.example.mall.api.cart.dto.CartQueryDTO;

import java.util.List;

/**
 * TODO
 *
 * @version 1.0
 * @Author lee
 * @Since 1.0
 * @date 2026/7/24
 */
public interface ICartService {
    /**
     * 添加到购物车
     *
     * @param cartDTO
     */
    void addToCart(CartCreateDTO cartDTO);
    /**
     * 批量添加到购物车
     * @param carts
     */
    void addToCart(List<CartCreateDTO> carts);
    /**
     * 获取购物车列表
     *
     * @return
     */
    Page<CartDTO> page(CartQueryDTO cartQueryDTO);
    /**
     * 获取用户购物车列表
     *
     * @param userId
     */
    List<CartDTO> list(String userId);
    /**
     * 删除购物车
     *
     * @param id
     */
    void removeCart(String id);
    /**
     * 批量删除购物车
     *
     * @param ids
     */
    void removeCart(List<String> ids);

}
