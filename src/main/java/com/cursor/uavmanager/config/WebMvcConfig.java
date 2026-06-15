// Web MVC 配置：注册拦截器等
package com.cursor.uavmanager.config;

import com.cursor.uavmanager.interceptor.RequestLogInterceptor;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/**
 * Spring MVC 扩展配置。
 * 这里用来注册「请求日志拦截器」。
 */
@Configuration
public class WebMvcConfig implements WebMvcConfigurer {

    private final RequestLogInterceptor requestLogInterceptor;

    public WebMvcConfig(RequestLogInterceptor requestLogInterceptor) {
        this.requestLogInterceptor = requestLogInterceptor;
    }

    /**
     * 注册拦截器：每个请求进来时打印 URL、方法、参数
     */
    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(requestLogInterceptor)
                .addPathPatterns("/**")              // 拦截所有路径
                .excludePathPatterns("/static/**");  // 静态资源不打印日志
    }
}
