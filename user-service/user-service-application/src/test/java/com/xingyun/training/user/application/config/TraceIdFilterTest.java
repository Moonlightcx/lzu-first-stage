package com.xingyun.training.user.application.config;

import com.xingyun.training.user.common.domain.constants.AuthConstants;
import jakarta.servlet.FilterChain;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import org.slf4j.MDC;

import java.util.concurrent.atomic.AtomicReference;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

/**
 * <p> @description 单元测试：TraceIdFilter，按 AAA（Arrange / Act / Assert）组织。
 *
 * @author : 训练项目组
 * @date : 2026-12-28
 **/
class TraceIdFilterTest {

    @AfterEach
    void tearDown() {
        MDC.clear();
    }

    @Test
    void shouldReuseIncomingTraceIdAndClearMdcAfterRequest() throws Exception {
        // Arrange
        TraceIdFilter filter = new TraceIdFilter();
        HttpServletRequest request = mock(HttpServletRequest.class);
        HttpServletResponse response = mock(HttpServletResponse.class);
        when(request.getHeader(AuthConstants.TRACE_ID_HEADER)).thenReturn(" trace-abc-123 ");
        AtomicReference<String> capturedTraceId = new AtomicReference<>();
        FilterChain chain = (req, res) -> capturedTraceId.set(MDC.get(AuthConstants.MDC_TRACE_ID_KEY));

        // Act
        filter.doFilter(request, response, chain);

        // Assert
        assertEquals("trace-abc-123", capturedTraceId.get());
        verify(response).setHeader(AuthConstants.TRACE_ID_HEADER, "trace-abc-123");
        assertNull(MDC.get(AuthConstants.MDC_TRACE_ID_KEY));
    }

    @Test
    void shouldGenerateTraceIdWhenHeaderMissing() throws Exception {
        // Arrange
        TraceIdFilter filter = new TraceIdFilter();
        HttpServletRequest request = mock(HttpServletRequest.class);
        HttpServletResponse response = mock(HttpServletResponse.class);
        when(request.getHeader(AuthConstants.TRACE_ID_HEADER)).thenReturn(null);
        AtomicReference<String> capturedTraceId = new AtomicReference<>();
        FilterChain chain = (req, res) -> capturedTraceId.set(MDC.get(AuthConstants.MDC_TRACE_ID_KEY));

        // Act
        filter.doFilter(request, response, chain);

        // Assert
        assertNotNull(capturedTraceId.get());
        assertFalse(capturedTraceId.get().isBlank());
        verify(response).setHeader(AuthConstants.TRACE_ID_HEADER, capturedTraceId.get());
        assertNull(MDC.get(AuthConstants.MDC_TRACE_ID_KEY));
    }
}
