package com.xingyun.training.user.application.config;

import com.xingyun.training.user.common.domain.constants.UserApiConstants;

import com.xingyun.training.user.application.config.TokenInterceptor;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/**
 * <p> @description Web/异常配置。
 *
 * @author : 训练项目组
 * @date : 2026-11-28
 **/
@Configuration
public class WebMvcConfig implements WebMvcConfigurer {

    /** 登录 token 拦截器 */
    private final TokenInterceptor tokenInterceptor;

    public WebMvcConfig(TokenInterceptor tokenInterceptor) {
        this.tokenInterceptor = tokenInterceptor;
    }

    /** addInterceptors。 */
    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(tokenInterceptor)
                .addPathPatterns("/api/**")
                .excludePathPatterns(
                        UserApiConstants.ACCOUNT_LOGIN,
                        UserApiConstants.ACCOUNT_SMS_CODE,
                        UserApiConstants.BUYER_REGISTER,
                        UserApiConstants.SELLER_REGISTER
                );
    }
}
