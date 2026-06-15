// 拦截器包：在 Controller 执行前后做统一处理
package com.cursor.uavmanager.interceptor;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * 请求日志拦截器。
 * 每个 HTTP 请求进入 Controller 之前，在控制台/日志里打印请求信息，方便调试。
 */
@Component // 交给 Spring 管理，WebMvcConfig 会注册它
public class RequestLogInterceptor implements HandlerInterceptor {

    private static final Logger log = LoggerFactory.getLogger(RequestLogInterceptor.class);

    /**
     * 在 Controller 方法执行【之前】调用。
     * 返回 true 表示继续执行；false 则中断请求。
     */
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) {
        String params = "";
        Map<String, String[]> parameterMap = request.getParameterMap();
        if (parameterMap != null && !parameterMap.isEmpty()) {
            // 把 ?a=1&b=2 或表单参数拼成字符串
            params = parameterMap.entrySet().stream()
                    .map(e -> e.getKey() + "=" + String.join(",", e.getValue()))
                    .collect(Collectors.joining("&"));
        }
        // 打印：方法 GET/POST、URI、查询串、参数
        log.info("REQ {} {}{} params={}",
                request.getMethod(),
                request.getRequestURI(),
                request.getQueryString() == null ? "" : ("?" + request.getQueryString()),
                params);
        return true; // 放行，继续到 Controller
    }
}
