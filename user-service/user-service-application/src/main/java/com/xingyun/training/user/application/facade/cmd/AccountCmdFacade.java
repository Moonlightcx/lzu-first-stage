package com.xingyun.training.user.application.facade.cmd;

import com.xingyun.training.user.client.domain.request.account.ChangePasswordRequest;
import com.xingyun.training.user.client.domain.request.account.CreateAccountRequest;
import com.xingyun.training.user.client.domain.request.account.LoginRequest;
import com.xingyun.training.user.client.domain.request.account.SmsCodeRequest;
import com.xingyun.training.user.client.domain.response.account.AccountResponse;
import com.xingyun.training.user.client.domain.response.account.LoginResponse;
import com.xingyun.training.user.client.domain.response.account.SmsCodeResponse;

/**
 * <p> @description 写操作门面。
 *
 * @author : 训练项目组
 * @date : 2026-11-28
 **/
public interface AccountCmdFacade {
    /** 登录。 */
    LoginResponse login(LoginRequest request);
    /** 创建。 */

    AccountResponse create(CreateAccountRequest request);
    /** 修改密码。 */

    void changePassword(Long accountId, ChangePasswordRequest request);
    /** 修改状态。 */

    void updateStatus(Long accountId, Integer status);
    /** 登出。 */

    void logout();

    /**
     * 发送短信验证码。
     */
    SmsCodeResponse sendSmsCode(SmsCodeRequest request);
}
