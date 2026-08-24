package com.example.mall.api.user.dto;

import lombok.Data;

import java.io.Serializable;

/**
 * TODO
 *
 * @version 1.0
 * @Author lee
 * @Since 1.0
 * @date 2026/7/10
 */
@Data
public class LoginDTO implements Serializable {
    private static final long serialVersionUID = 1L;
    private String username;
    private String password;
}
