package com.xingyun.training.user.application.config;

import com.xingyun.training.user.domain.aggregate.account.valueobject.LoginUser;
import com.xingyun.training.user.domain.service.TokenService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

import java.io.IOException;

/**
 * <p> @description 登录 token 拦截器：校验 Bearer token 并写入上下文。
 * <p> 示例简化：只校验签名/过期，不查账号状态；禁用账号后已签发 token 到期前仍有效。
 * 生产环境需要 token 黑名单/版本号或每次校验账号状态。
 *
 * @author : 训练项目组
 * @date : 2026-11-28
 **/
@Component
public class TokenInterceptor implements HandlerInterceptor {

    /** Token 端口，用于解析 JWT */
    private final TokenService tokenService;

    public TokenInterceptor(TokenService tokenService) {
        this.tokenService = tokenService;
    }

    /**
     * 校验 Authorization: Bearer <token>，成功后将登录用户放入 UserContext。
     */
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler)
            throws IOException {
        if ("OPTIONS".equalsIgnoreCase(request.getMethod())) {
            return true;
        }
        String authorization = request.getHeader("Authorization");
        if (authorization == null || !authorization.startsWith("Bearer ")) {
            writeUnauthorized(response, "缺少 token");
            return false;
        }
        try {
            LoginUser loginUser = tokenService.parse(authorization.substring(7));
            UserContext.set(loginUser);
            return true;
        } catch (Exception e) {
            writeUnauthorized(response, "token 无效或已过期");
            return false;
        }
    }

    /**
     * 请求结束必须清理 ThreadLocal，避免线程复用导致串号。
     */
    @Override
    public void afterCompletion(HttpServletRequest request, HttpServletResponse response,
                                Object handler, Exception ex) {
        UserContext.clear();
    }

    private void writeUnauthorized(HttpServletResponse response, String message) throws IOException {
        response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
        response.setContentType("application/json;charset=UTF-8");
        response.getWriter().write("{\"code\":401,\"message\":\"" + message + "\",\"data\":null}");
    }
}
