package com.xingyun.training.user.application.facade.impl.account;

import com.xingyun.training.user.common.util.ResponseUtil;

import com.xingyun.training.user.application.config.UserContextHolder;
import com.xingyun.training.user.application.facade.cmd.AccountCmdFacade;
import com.xingyun.training.user.application.facade.query.AccountQueryFacade;
import com.xingyun.training.user.client.domain.request.account.ChangePasswordRequest;
import com.xingyun.training.user.client.domain.request.account.CreateAccountRequest;
import com.xingyun.training.user.client.domain.request.account.LoginRequest;
import com.xingyun.training.user.client.domain.request.account.SmsCodeRequest;
import com.xingyun.training.user.client.domain.request.account.UpdateStatusRequest;
import com.xingyun.training.user.client.domain.response.account.AccountResponse;
import com.xingyun.training.user.client.domain.response.account.LoginResponse;
import com.xingyun.training.user.client.domain.response.account.SmsCodeResponse;
import com.xingyun.training.user.client.facade.AccountFacade;
import com.xingyun.training.user.common.domain.dto.PageResult;
import com.xingyun.training.user.common.domain.response.ApiResponse;
import com.xingyun.training.user.common.exception.BizException;
import com.xingyun.training.user.common.exception.UserServiceErrorCode;
import com.xingyun.training.user.domain.aggregate.account.valueobject.UserContext;
import org.springframework.stereotype.Service;

/**
 * <p> @description 账号 Facade 实现：只做参数准备和流程编排，不暴露 HTTP。
 * <p> HTTP 入口在 application/controller/AccountController。
 *
 * @author : 训练项目组
 * @date : 2026-11-28
 **/
@Service
public class AccountFacadeImpl implements AccountFacade {

    private final AccountCmdFacade accountCmdFacade;
    private final AccountQueryFacade accountQueryFacade;

    public AccountFacadeImpl(AccountCmdFacade accountCmdFacade,
                             AccountQueryFacade accountQueryFacade) {
        this.accountCmdFacade = accountCmdFacade;
        this.accountQueryFacade = accountQueryFacade;
    }

    /** 创建。 */
    @Override
    public ApiResponse<AccountResponse> create(CreateAccountRequest request) {
        return ResponseUtil.success(accountCmdFacade.create(request));
    }

    /** 登录。 */
    @Override
    public ApiResponse<LoginResponse> login(LoginRequest request) {
        return ResponseUtil.success(accountCmdFacade.login(request));
    }

    /** 登出。 */
    @Override
    public ApiResponse<Void> logout() {
        accountCmdFacade.logout();
        return ResponseUtil.success();
    }

    /** 查询当前用户。 */
    @Override
    public ApiResponse<AccountResponse> me() {
        return ResponseUtil.success(accountQueryFacade.me());
    }

    /**
     * 账号详情。示例简化：未实现 RBAC，生产需在此处加权限校验。
     */
    @Override
    public ApiResponse<AccountResponse> detail(Long accountId) {
        return ResponseUtil.success(accountQueryFacade.detail(accountId));
    }

    /**
     * 账号分页。示例简化：未实现 RBAC，生产需限制管理员访问。
     */
    @Override
    public ApiResponse<PageResult<AccountResponse>> page(int page, int size, String keyword, Integer status) {
        return ResponseUtil.success(accountQueryFacade.page(page, size, keyword, status));
    }

    /**
     * 启停账号。示例简化：只允许本人操作；生产由管理员/权限系统控制。
     */
    @Override
    public ApiResponse<Void> updateStatus(Long accountId, UpdateStatusRequest request) {
        UserContext current = UserContextHolder.get();
        if (current == null) {
            throw new BizException(UserServiceErrorCode.UNAUTHORIZED);
        }
        if (!current.getAccountId().equals(accountId)) {
            throw new BizException(UserServiceErrorCode.ONLY_OPERATE_SELF_ACCOUNT);
        }
        accountCmdFacade.updateStatus(accountId, request.getStatus());
        return ResponseUtil.success();
    }

    /** 修改密码。 */
    @Override
    public ApiResponse<Void> changePassword(Long accountId, ChangePasswordRequest request) {
        UserContext current = UserContextHolder.get();
        if (current == null) {
            throw new BizException(UserServiceErrorCode.UNAUTHORIZED);
        }
        if (!current.getAccountId().equals(accountId)) {
            throw new BizException(UserServiceErrorCode.ONLY_MODIFY_SELF_PASSWORD);
        }
        accountCmdFacade.changePassword(accountId, request);
        return ResponseUtil.success();
    }

    /** 发送短信验证码。 */
    @Override
    public ApiResponse<SmsCodeResponse> sendSmsCode(SmsCodeRequest request) {
        return ResponseUtil.success(accountCmdFacade.sendSmsCode(request));
    }
}
