package com.xingyun.training.user.application.config;

import com.xingyun.training.user.common.domain.constants.AuthConstants;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.MDC;
import org.springframework.core.Ordered;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.UUID;

/**
 * <p> @description 链路追踪过滤器：读取或生成 X-Trace-Id 写入 MDC，供 ELK 日志串联排查。
 *
 * @author : 训练项目组
 * @date : 2026-12-28
 **/
@Component
@Order(Ordered.HIGHEST_PRECEDENCE)
public class TraceIdFilter extends OncePerRequestFilter {

    /**
     * 优先复用上游透传的 X-Trace-Id，缺失时自动生成，请求结束后清理 MDC 避免线程复用串号。
     */
    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response,
                                    FilterChain filterChain) throws ServletException, IOException {
        String traceId = request.getHeader(AuthConstants.TRACE_ID_HEADER);
        if (traceId == null || traceId.isBlank()) {
            traceId = UUID.randomUUID().toString().replace("-", "");
        } else {
            traceId = traceId.trim();
        }
        MDC.put(AuthConstants.MDC_TRACE_ID_KEY, traceId);
        response.setHeader(AuthConstants.TRACE_ID_HEADER, traceId);
        try {
            filterChain.doFilter(request, response);
        } finally {
            MDC.remove(AuthConstants.MDC_TRACE_ID_KEY);
        }
    }
}
