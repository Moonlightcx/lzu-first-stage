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

    /** 转换为 VO。 */

    LoginResponseVO toVO(LoginResponse response);
    /** 转换为 VO。 */

    AccountResponseVO toVO(AccountResponse response);
    /** 转换为 VO。 */

    SmsCodeResponseVO toVO(SmsCodeResponse response);
}
