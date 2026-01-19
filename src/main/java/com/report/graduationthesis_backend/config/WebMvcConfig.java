package com.report.graduationthesis_backend.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

//跨域配置类

@Configuration
public class WebMvcConfig implements WebMvcConfigurer {

    @Override
    public void addCorsMappings(CorsRegistry registry){
        registry.addMapping("/**")
                .allowedOriginPatterns("*")//允许所有前端来源
                .allowedMethods("GET","POST","PUT","DELETE","OPTIONS")//允许的HTTP请求方法
                .allowCredentials(true)//允许携带Cookie
                .maxAge(3600);//请求有效期3600秒
    }
}
