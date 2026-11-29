package com.xingyun.training.user.application.converter;

import com.xingyun.training.user.application.domain.request.account.AccountPageQueryRequestVO;
import com.xingyun.training.user.application.domain.request.account.ChangePasswordRequestVO;
import com.xingyun.training.user.application.domain.request.account.CreateAccountRequestVO;
import com.xingyun.training.user.application.domain.request.account.LoginRequestVO;
import com.xingyun.training.user.application.domain.request.account.SmsCodeRequestVO;
import com.xingyun.training.user.application.domain.request.account.UpdateStatusRequestVO;
import com.xingyun.training.user.client.domain.request.account.AccountPageQueryRequest;
import com.xingyun.training.user.client.domain.request.account.ChangePasswordRequest;
import com.xingyun.training.user.client.domain.request.account.CreateAccountRequest;
import com.xingyun.training.user.client.domain.request.account.LoginRequest;
import com.xingyun.training.user.client.domain.request.account.SmsCodeRequest;
import com.xingyun.training.user.client.domain.request.account.UpdateStatusRequest;
import org.mapstruct.Mapper;

/**
 * <p> @description 账号 RequestVO -> Request 转换器。
 *
 * @author : 训练项目组
 * @date : 2026-11-29
 **/
@Mapper(componentModel = "spring")
public interface AccountRequestConverter {
    /** 转换为 Request。 */

    LoginRequest toRequest(LoginRequestVO vo);
    /** 转换为 Request。 */

    CreateAccountRequest toRequest(CreateAccountRequestVO vo);
    /** 转换为 Request。 */

    ChangePasswordRequest toRequest(ChangePasswordRequestVO vo);
    /** 转换为 Request。 */

    UpdateStatusRequest toRequest(UpdateStatusRequestVO vo);
    /** 转换为 Request。 */

    AccountPageQueryRequest toRequest(AccountPageQueryRequestVO vo);
    /** 转换为 Request。 */

    SmsCodeRequest toRequest(SmsCodeRequestVO vo);
}
