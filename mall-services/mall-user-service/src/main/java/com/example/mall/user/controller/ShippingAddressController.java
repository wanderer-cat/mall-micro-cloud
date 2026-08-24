package com.example.mall.user.controller;

import com.example.mall.api.user.dto.ShippingAddressDTO;
import com.example.mall.common.util.vo.Result;
import com.example.mall.user.domain.entity.ShippingAddress;
import com.example.mall.user.service.IShippingAddressService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 * 用户收货地址表 前端控制器
 * </p>
 *
 * @author lee
 * @since 2026-07-08
 */
@Tag(name = "收货地址接口")
@RestController
@RequestMapping("/shippingAddress")
public class ShippingAddressController {
@Autowired
    private IShippingAddressService shippingAddressService;
@Operation(summary = "获取用户收货地址列表")
@GetMapping("/{userId}")
    public Result<List<ShippingAddressDTO>> listByUserId(@PathVariable String userId) {
    List<ShippingAddressDTO> list = shippingAddressService.listByUserId(userId);
    return Result.success(list);
    }
    @Operation(summary = "保存或修改用户收货地址")
    @PostMapping("/saveOrUpdate")
    public boolean saveOrUpdate(@RequestBody ShippingAddress shippingAddress) {
        return shippingAddressService.saveOrUpdate(shippingAddress);
    }
}
