package com.example.mall.common.constant;

import lombok.Getter;

import static net.sf.jsqlparser.parser.feature.Feature.desc;

/**
 * TODO
 *
 * @version 1.0
 * @Author lee
 * @Since 1.0
 * @date 2026/7/11
 */

/**
 * 默认状态
 */
@Getter
public enum DefaultStatusEnum {
    NOT_DEFAULT(0, "非默认"),
    DEFAULT(1, "默认");
    private Integer code;
    private String desc;
    DefaultStatusEnum(Integer code, String message) {
        this.code = code;
        this.desc = desc;
    }
    public Integer getCode() {
        return code;
    }
    public String getDesc() {
        return desc;
    }
    public static DefaultStatusEnum getByCode(Integer code){
        for (DefaultStatusEnum value : DefaultStatusEnum.values()) {
            if (value.getCode().equals(code)) {
                return value;
            }
        }
        return null;
    }
}

