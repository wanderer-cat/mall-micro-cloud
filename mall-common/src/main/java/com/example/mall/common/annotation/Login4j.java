package com.example.mall.common.annotation;

import java.lang.annotation.*;

/**
 * TODO
 *
 * @version 1.0
 * @Author lee
 * @Since 1.0
 * @date 2026/7/11
 */
    @Target(ElementType.METHOD)
    @Retention(RetentionPolicy.RUNTIME)
    @Documented
    public @interface Login4j {
        // 日志描述
        String value() default "用户登录";

}
