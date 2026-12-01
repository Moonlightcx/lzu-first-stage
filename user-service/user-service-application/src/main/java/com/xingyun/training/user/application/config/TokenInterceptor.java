package com.xingyun.training.user.application.config;

import com.xingyun.training.user.common.util.ResponseUtil;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.xingyun.training.user.common.domain.constants.AuthConstants;
import com.xingyun.training.user.common.domain.response.ApiResponse;
import com.xingyun.training.user.common.exception.UserServiceErrorCode;
import com.xingyun.training.user.domain.aggregate.account.valueobject.UserContext;
import com.xingyun.training.user.application.ability.TokenAbilityProvider;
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

    /** Token 能力提供者，用于解析 token */
    private final TokenAbilityProvider tokenAbilityProvider;
    /** JSON 序列化，用于统一未登录响应 */
    private final ObjectMapper objectMapper;

    public TokenInterceptor(TokenAbilityProvider tokenAbilityProvider, ObjectMapper objectMapper) {
        this.tokenAbilityProvider = tokenAbilityProvider;
        this.objectMapper = objectMapper;
    }

    /**
     * 校验 Authorization: Bearer <token>，成功后将登录用户放入 UserContextHolder。
     */
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler)
            throws IOException {
        if (AuthConstants.HTTP_METHOD_OPTIONS.equalsIgnoreCase(request.getMethod())) {
            return true;
        }
        String authorization = request.getHeader(AuthConstants.TOKEN_HEADER);
        if (authorization == null || !authorization.startsWith(AuthConstants.BEARER_PREFIX)) {
            writeUnauthorized(response);
            return false;
        }
        try {
            UserContext userContext = tokenAbilityProvider.getDefault().parse(
                    authorization.substring(AuthConstants.BEARER_PREFIX_LENGTH));
            UserContextHolder.set(userContext);
            return true;
        } catch (Exception e) {
            writeUnauthorized(response);
            return false;
        }
    }

    /**
     * 请求结束必须清理 ThreadLocal，避免线程复用导致串号。
     */
    @Override
    public void afterCompletion(HttpServletRequest request, HttpServletResponse response,
                                Object handler, Exception ex) {
        UserContextHolder.clear();
    }

    /**
     * 统一写出未登录响应，不拼接 JSON 字符串。
     */
    private void writeUnauthorized(HttpServletResponse response) throws IOException {
        response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
        response.setContentType(AuthConstants.CONTENT_TYPE_JSON_UTF8);
        objectMapper.writeValue(response.getWriter(),
                ResponseUtil.error(UserServiceErrorCode.UNAUTHORIZED));
    }
}
