package com.example.mall.common.constant;

import lombok.Getter;

/**
 * TODO
 *
 * @version 1.0
 * @Author lee
 * @Since 1.0
 * @date 2026/8/11
 */
@Getter
public enum TradeEnum {
    TRADE_SUCCESS("TRADE_SUCCESS"),
    TRADE_FAIL("TRADE_FAIL");
    private String msg;
    TradeEnum(String msg) {
        this.msg = msg;
    }
}
