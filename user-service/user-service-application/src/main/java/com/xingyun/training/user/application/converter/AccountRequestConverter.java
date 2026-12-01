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
