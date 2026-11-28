package com.xingyun.training.user.application.cmd;

import com.xingyun.training.user.client.request.ChangePasswordRequest;
import com.xingyun.training.user.client.request.CreateAccountRequest;
import com.xingyun.training.user.client.request.LoginRequest;
import com.xingyun.training.user.client.response.AccountResponse;
import com.xingyun.training.user.client.response.LoginResponse;

/**
 * <p> @description 写操作门面。
 *
 * @author : 训练项目组
 * @date : 2026-11-28
 **/
public interface AccountCmdFacade {
    LoginResponse login(LoginRequest request);

    AccountResponse create(CreateAccountRequest request);

    void changePassword(Long accountId, ChangePasswordRequest request);

    void updateStatus(Long accountId, Integer status);

    void logout();
}
