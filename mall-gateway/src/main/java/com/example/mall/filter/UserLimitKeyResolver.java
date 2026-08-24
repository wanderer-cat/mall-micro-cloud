package com.example.mall.filter;

import com.example.mall.common.util.JwtUtil;
import io.jsonwebtoken.Claims;
import org.springframework.beans.factory.annotation.Autowired;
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
public class UserLimitKeyResolver {
    @Autowired
    private JwtUtil jwtUtil;
    @Bean
    public KeyResolver userKeyResolver() {
        return exchange -> {
            // 从Token中解析用户ID
            String token = exchange.getRequest().getHeaders()
                    .getFirst("Authorization");
            Claims claims = jwtUtil.parseToken(token);
            return Mono.just("seckill:user:" + claims.getSubject());
        };
    }
}
