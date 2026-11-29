package com.xingyun.training.user.application.converter;

import com.xingyun.training.user.application.domain.response.account.AccountResponseVO;
import com.xingyun.training.user.application.domain.response.account.LoginResponseVO;
import com.xingyun.training.user.application.domain.response.account.SmsCodeResponseVO;
import com.xingyun.training.user.client.domain.response.account.AccountResponse;
import com.xingyun.training.user.client.domain.response.account.LoginResponse;
import com.xingyun.training.user.client.domain.response.account.SmsCodeResponse;
import org.mapstruct.Mapper;

/**
 * <p> @description 账号 Response -> ResponseVO 转换器。
 *
 * @author : 训练项目组
 * @date : 2026-11-29
 **/
@Mapper(componentModel = "spring")
public interface AccountVOConverter {
    /** 转换为 VO。 */

    LoginResponseVO toVO(LoginResponse response);
    /** 转换为 VO。 */

    AccountResponseVO toVO(AccountResponse response);
    /** 转换为 VO。 */

    SmsCodeResponseVO toVO(SmsCodeResponse response);
}
