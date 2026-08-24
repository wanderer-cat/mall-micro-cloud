package com.example.mall.common.config;

import com.example.mall.common.interceptor.AuthorizationInterceptor;
import com.example.mall.common.interceptor.LoginInterceptor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

//@Configuration
public class WebConfig implements WebMvcConfigurer {
    @Autowired
    private LoginInterceptor loginInterceptor;
    @Autowired
    private AuthorizationInterceptor authorizationInterceptor;

    @Override
    public void addCorsMappings(CorsRegistry registry) {


    }

    /**
     * 注册拦截器，可以注册多个拦截器
     *
     * @param registry
     */
    @Override
    public void addInterceptors(InterceptorRegistry registry) {
//        registry.addInterceptor(authorizationInterceptor)
//                .addPathPatterns("/**") // 拦截所有地址（需要登录就能访问）
//                // 放行swagger（不需要登录就能访问）
//                .excludePathPatterns("/swagger-ui/**", "/v3/api-docs/**", "/doc.html", "/webjars/**")
//                // 放行接口（不需要登录就能访问）
//                .excludePathPatterns("/login","/user/userInfo/register",
//                        "/product/**","category/**","/brand/**",
//                        "/page/**","/th/**","/feign/**","/connect/**");
//    }
    }
}
