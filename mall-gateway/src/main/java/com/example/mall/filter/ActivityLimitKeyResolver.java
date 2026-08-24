package com.example.mall.filter;

import org.springframework.cloud.gateway.filter.ratelimit.KeyResolver;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import reactor.core.publisher.Mono;

/**
 * TODO
 *
 * @version 1.0
 * @Author lee
 * @Since 1.0
 * @date 2026/8/19
 */
@Configuration
public class ActivityLimitKeyResolver  {
    @Bean
    public KeyResolver activityKeyResolver() {
        return exchange -> {
            // 从请求参数中获取活动ID
            String activityId = exchange.getRequest().getQueryParams()
                    .getFirst("activityId");
            return Mono.just("seckill:activity:" + activityId);
        };
    }
}
