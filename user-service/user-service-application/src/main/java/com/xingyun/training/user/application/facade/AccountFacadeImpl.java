package com.xingyun.training.user.application.facade;

import com.xingyun.training.user.application.cmd.AccountCmdFacade;
import com.xingyun.training.user.application.query.AccountQueryFacade;
import com.xingyun.training.user.application.security.UserContext;
import com.xingyun.training.user.client.facade.AccountFacade;
import com.xingyun.training.user.client.request.ChangePasswordRequest;
import com.xingyun.training.user.client.request.CreateAccountRequest;
import com.xingyun.training.user.client.request.LoginRequest;
import com.xingyun.training.user.client.request.UpdateStatusRequest;
import com.xingyun.training.user.client.response.AccountResponse;
import com.xingyun.training.user.client.response.LoginResponse;
import com.xingyun.training.user.common.api.ApiResponse;
import com.xingyun.training.user.common.api.ErrorCode;
import com.xingyun.training.user.common.api.PageResult;
import com.xingyun.training.user.common.exception.BizException;
import com.xingyun.training.user.common.model.LoginUser;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AccountFacadeImpl implements AccountFacade {

    private final AccountCmdFacade accountCmdFacade;
    private final AccountQueryFacade accountQueryFacade;

    public AccountFacadeImpl(AccountCmdFacade accountCmdFacade, AccountQueryFacade accountQueryFacade) {
        this.accountCmdFacade = accountCmdFacade;
        this.accountQueryFacade = accountQueryFacade;
    }

    @Override
    public ApiResponse<AccountResponse> create(@Valid @RequestBody CreateAccountRequest request) {
        return ApiResponse.success(accountCmdFacade.create(request));
    }

    @Override
    public ApiResponse<LoginResponse> login(@Valid @RequestBody LoginRequest request) {
        return ApiResponse.success(accountCmdFacade.login(request));
    }

    @Override
    public ApiResponse<Void> logout() {
        accountCmdFacade.logout();
        return ApiResponse.success();
    }

    @Override
    public ApiResponse<AccountResponse> me() {
        return ApiResponse.success(accountQueryFacade.me());
    }

    @Override
    public ApiResponse<AccountResponse> detail(@PathVariable("accountId") Long accountId) {
        return ApiResponse.success(accountQueryFacade.detail(accountId));
    }

    @Override
    public ApiResponse<PageResult<AccountResponse>> page(
            @RequestParam(name = "page", defaultValue = "1") int page,
            @RequestParam(name = "size", defaultValue = "10") int size,
            @RequestParam(name = "keyword", required = false) String keyword,
            @RequestParam(name = "status", required = false) Integer status) {
        return ApiResponse.success(accountQueryFacade.page(page, size, keyword, status));
    }

    @Override
    public ApiResponse<Void> updateStatus(@PathVariable("accountId") Long accountId, @RequestBody UpdateStatusRequest request) {
        accountCmdFacade.updateStatus(accountId, request.getStatus());
        return ApiResponse.success();
    }

    @Override
    public ApiResponse<Void> changePassword(@PathVariable("accountId") Long accountId,
                                            @Valid @RequestBody ChangePasswordRequest request) {
        LoginUser current = UserContext.get();
        if (current == null) {
            throw new BizException(ErrorCode.UNAUTHORIZED);
        }
        if (!current.getAccountId().equals(accountId)) {
            throw new BizException(ErrorCode.FORBIDDEN, "只能修改自己的密码");
        }
        accountCmdFacade.changePassword(accountId, request);
        return ApiResponse.success();
    }
}
