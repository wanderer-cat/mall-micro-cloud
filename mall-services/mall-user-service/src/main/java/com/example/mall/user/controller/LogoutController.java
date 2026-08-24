package com.example.mall.user.controller;

import com.example.mall.common.util.JwtUtil;
import com.example.mall.common.util.vo.Result;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * TODO
 *
 * @version 1.0
 * @Author lee
 * @Since 1.0
 * @date 2026/8/5
 */
@Tag(name = "用户登出模块")
@RestController
@RequestMapping("/logout")
public class LogoutController {
    @Autowired
    private JwtUtil jwtUtil;
    @Operation(summary = "用户登出")
    @PostMapping("")
    public Result logout(Long userId) {
        jwtUtil.logout(userId);
        return Result.success();
    }
}
