package com.xingyun.training.user.application.converter;

import com.xingyun.training.user.application.domain.response.account.AccountResponseVO;
import com.xingyun.training.user.application.domain.response.account.LoginResponseVO;
import com.xingyun.training.user.application.domain.response.account.SmsCodeResponseVO;
import com.xingyun.training.user.client.domain.response.account.AccountResponse;
import com.xingyun.training.user.client.domain.response.account.LoginResponse;
import com.xingyun.training.user.client.domain.response.account.SmsCodeResponse;
import org.mapstruct.Builder;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

/**
 * <p> @description 账号 Response -> ResponseVO 转换器。
 *
 * @author : 训练项目组
 * @date : 2026-11-29
 **/
@Mapper(builder = @Builder(disableBuilder = true))
public interface AccountVOConverter {

    /** 静态转换器实例，直接通过 INSTANCE 使用，不交给 Spring 注入。 */
    AccountVOConverter INSTANCE = Mappers.getMapper(AccountVOConverter.class);

    /** 将登录响应 DTO 转换为登录响应 VO。 */
    LoginResponseVO toVO(LoginResponse response);

    /** 将账号响应 DTO 转换为账号响应 VO。 */
    AccountResponseVO toVO(AccountResponse response);

    /** 将短信验证码响应 DTO 转换为短信验证码响应 VO。 */
    SmsCodeResponseVO toVO(SmsCodeResponse response);
}
