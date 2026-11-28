package com.xingyun.training.user.application.cmd.impl;

import com.xingyun.training.user.application.cmd.AccountCmdFacade;
import com.xingyun.training.user.application.converter.AccountConverter;
import com.xingyun.training.user.application.domain.AccountDomainFacade;
import com.xingyun.training.user.domain.service.TokenService;
import com.xingyun.training.user.client.request.ChangePasswordRequest;
import com.xingyun.training.user.client.request.CreateAccountRequest;
import com.xingyun.training.user.client.request.LoginRequest;
import com.xingyun.training.user.client.response.AccountResponse;
import com.xingyun.training.user.client.response.LoginResponse;
import com.xingyun.training.user.common.api.ErrorCode;
import com.xingyun.training.user.common.exception.BizException;
import com.xingyun.training.user.common.model.LoginUser;
import com.xingyun.training.user.common.model.UserStatus;
import com.xingyun.training.user.common.model.UserType;
import com.xingyun.training.user.domain.model.account.Account;
import com.xingyun.training.user.domain.model.account.Password;
import com.xingyun.training.user.domain.service.AccountDomainService;
import com.xingyun.training.user.domain.service.PasswordHasher;
import org.springframework.stereotype.Service;

/**
 * <p> @description 写操作门面。
 *
 * @author : 训练项目组
 * @date : 2026-11-28
 **/
@Service
public class AccountCmdFacadeImpl implements AccountCmdFacade {

    private final AccountDomainFacade accountDomainFacade;
    private final PasswordHasher passwordHasher;
    private final TokenService tokenService;

    public AccountCmdFacadeImpl(AccountDomainFacade accountDomainFacade,
                                PasswordHasher passwordHasher,
                                TokenService tokenService) {
        this.accountDomainFacade = accountDomainFacade;
        this.passwordHasher = passwordHasher;
        this.tokenService = tokenService;
    }

    /**
     * 密码登录：查账号 -> 校验状态/密码 -> 签发 JWT。
     */
    @Override
    public LoginResponse login(LoginRequest request) {
        String accountName = AccountDomainService.normalizeAccount(request.getAccount());
        Account account = accountDomainFacade.getByAccount(accountName);
        AccountDomainService.checkLogin(account, request.getPassword(), passwordHasher);

        LoginUser loginUser = new LoginUser(account.getId(), account.getId(),
                account.getRole().name(), account.getName());
        LoginResponse response = new LoginResponse();
        response.setToken(tokenService.issue(loginUser));
        response.setAccountId(account.getId());
        response.setUserId(account.getId());
        response.setRole(account.getRole().name());
        response.setName(account.getName());
        return response;
    }

    /**
     * 创建账号：账号唯一、密码 BCrypt、默认启用。
     */
    @Override
    public AccountResponse create(CreateAccountRequest request) {
        if (accountDomainFacade.getByAccount(request.getAccount()) != null) {
            throw new BizException(ErrorCode.ACCOUNT_EXISTS);
        }
        Account account = new Account();
        account.setAccount(request.getAccount().trim());
        account.setPassword(Password.of(passwordHasher.encode(request.getPassword())));
        account.setName(request.getName());
        account.setPhone(request.getPhone());
        account.setStatus(UserStatus.ENABLED);
        try {
            account.setRole(UserType.from(request.getRole()));
        } catch (IllegalArgumentException e) {
            throw new BizException(ErrorCode.PARAM_ERROR, "角色只能是 BUYER/SELLER");
        }
        return AccountConverter.toResponse(accountDomainFacade.create(account));
    }

    @Override
    public void changePassword(Long accountId, ChangePasswordRequest request) {
        // TODO 第一周作业：参考 AccountDomainFacade.changePassword
        throw new UnsupportedOperationException("TODO: 第一周作业 - 实现账号改密");
    }

    @Override
    public void updateStatus(Long accountId, Integer status) {
        // TODO 第一周作业：UserStatus.from + AccountDomainFacade.updateStatus
        throw new UnsupportedOperationException("TODO: 第一周作业 - 实现账号启停");
    }

    @Override
    public void logout() {
        // JWT 无状态，客户端丢弃 token 即可
    }
}
