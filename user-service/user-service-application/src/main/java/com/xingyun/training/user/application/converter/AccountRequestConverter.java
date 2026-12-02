package com.xingyun.training.user.application.converter;

import com.xingyun.training.user.application.domain.request.account.ChangePasswordRequestVO;
import com.xingyun.training.user.application.domain.request.account.CreateAccountRequestVO;
import com.xingyun.training.user.application.domain.request.account.LoginRequestVO;
import com.xingyun.training.user.application.domain.request.account.SmsCodeRequestVO;
import com.xingyun.training.user.application.domain.request.account.UpdateStatusRequestVO;
import com.xingyun.training.user.client.domain.request.account.ChangePasswordRequest;
import com.xingyun.training.user.client.domain.request.account.CreateAccountRequest;
import com.xingyun.training.user.client.domain.request.account.LoginRequest;
import com.xingyun.training.user.client.domain.request.account.SmsCodeRequest;
import com.xingyun.training.user.client.domain.request.account.UpdateStatusRequest;
import org.mapstruct.Builder;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

/**
 * <p> @description 账号 RequestVO -> Request 转换器。
 *
 * @author : 训练项目组
 * @date : 2026-11-29
 **/
@Mapper(builder = @Builder(disableBuilder = true))
public interface AccountRequestConverter {

    /** 静态转换器实例，直接通过 INSTANCE 使用，不交给 Spring 注入。 */
    AccountRequestConverter INSTANCE = Mappers.getMapper(AccountRequestConverter.class);

    /** 将登录 VO 转换为登录请求 DTO。 */
    LoginRequest toRequest(LoginRequestVO vo);

    /** 将创建账号 VO 转换为创建账号请求 DTO。 */
    CreateAccountRequest toRequest(CreateAccountRequestVO vo);

    /** 将修改密码 VO 转换为修改密码请求 DTO。 */
    ChangePasswordRequest toRequest(ChangePasswordRequestVO vo);

    /** 将账号启停 VO 转换为启停请求 DTO。 */
    UpdateStatusRequest toRequest(UpdateStatusRequestVO vo);

    /** 将短信验证码 VO 转换为短信验证码请求 DTO。 */
    SmsCodeRequest toRequest(SmsCodeRequestVO vo);
}
