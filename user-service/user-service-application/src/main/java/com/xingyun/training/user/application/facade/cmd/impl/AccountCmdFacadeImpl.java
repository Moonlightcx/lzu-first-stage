package com.xingyun.training.user.application.facade.cmd.impl;

import com.xingyun.training.user.application.facade.cmd.AccountCmdFacade;
import com.xingyun.training.user.application.converter.AccountConverter;
import com.xingyun.training.user.application.facade.domain.AccountDomainFacade;
import com.xingyun.training.user.domain.ability.sms.SmsAbility;
import com.xingyun.training.user.domain.service.TokenService;
import com.xingyun.training.user.client.domain.request.account.ChangePasswordRequest;
import com.xingyun.training.user.client.domain.request.account.CreateAccountRequest;
import com.xingyun.training.user.client.domain.request.account.LoginRequest;
import com.xingyun.training.user.client.domain.request.account.SmsCodeRequest;
import com.xingyun.training.user.client.domain.response.account.AccountResponse;
import com.xingyun.training.user.client.domain.response.account.LoginResponse;
import com.xingyun.training.user.client.domain.response.account.SmsCodeResponse;
import com.xingyun.training.user.common.exception.UserServiceErrorCode;
import com.xingyun.training.user.common.exception.BizException;
import com.xingyun.training.user.domain.aggregate.account.valueobject.LoginUser;
import com.xingyun.training.user.common.enums.account.UserStatusEnum;
import com.xingyun.training.user.common.enums.account.UserTypeEnum;
import com.xingyun.training.user.domain.aggregate.account.entity.AccountInfo;
import com.xingyun.training.user.domain.aggregate.account.root.Account;
import com.xingyun.training.user.domain.aggregate.account.valueobject.Password;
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
    private final AccountConverter accountConverter;
    private final SmsAbility smsAbility;

    public AccountCmdFacadeImpl(AccountDomainFacade accountDomainFacade,
                                PasswordHasher passwordHasher,
                                TokenService tokenService,
                                AccountConverter accountConverter,
                                SmsAbility smsAbility) {
        this.accountDomainFacade = accountDomainFacade;
        this.passwordHasher = passwordHasher;
        this.tokenService = tokenService;
        this.accountConverter = accountConverter;
        this.smsAbility = smsAbility;
    }

    /**
     * 密码登录：查账号 -> 校验状态/密码 -> 签发 JWT。
     */
    @Override
    public LoginResponse login(LoginRequest request) {
        String accountName = AccountDomainService.normalizeAccount(request.getAccount());
        Account account = accountDomainFacade.getByAccount(accountName);
        AccountDomainService.checkLogin(account, request.getPassword(), passwordHasher);

        AccountInfo info = account.getAccountInfo();
        LoginUser loginUser = new LoginUser(account.getId(), account.getId(),
                info.getRole().name(), info.getName());
        LoginResponse response = new LoginResponse();
        response.setToken(tokenService.issue(loginUser));
        response.setAccountId(account.getId());
        response.setUserId(account.getId());
        response.setRole(info.getRole().name());
        response.setName(info.getName());
        return response;
    }

    /**
     * 创建账号：账号唯一、密码 BCrypt、默认启用。
     */
    @Override
    public AccountResponse create(CreateAccountRequest request) {
        if (accountDomainFacade.getByAccount(request.getAccount()) != null) {
            throw new BizException(UserServiceErrorCode.ACCOUNT_EXISTS);
        }
        Account account = new Account();
        AccountInfo info = account.getAccountInfo();
        info.setAccount(request.getAccount().trim());
        info.setPassword(Password.of(passwordHasher.encode(request.getPassword())));
        info.setName(request.getName());
        info.setPhone(com.xingyun.training.user.domain.aggregate.account.valueobject.Phone.of(request.getPhone()));
        info.setStatus(UserStatusEnum.ENABLED);
        try {
            info.setRole(UserTypeEnum.from(request.getRole()));
        } catch (IllegalArgumentException e) {
            throw new BizException(UserServiceErrorCode.PARAM_ERROR, "角色只能是 BUYER/SELLER");
        }
        return accountConverter.toResponse(accountDomainFacade.create(account));
    }

    /** 修改密码。 */
    @Override
    public void changePassword(Long accountId, ChangePasswordRequest request) {
        // TODO 第一周作业：参考 AccountDomainFacade.changePassword
        throw new UnsupportedOperationException("TODO: 第一周作业 - 实现账号改密");
    }

    /** 修改状态。 */
    @Override
    public void updateStatus(Long accountId, Integer status) {
        // TODO 第一周作业：UserStatusEnum.from + AccountDomainFacade.updateStatus
        throw new UnsupportedOperationException("TODO: 第一周作业 - 实现账号启停");
    }

    /** 登出。 */
    @Override
    public void logout() {
        // JWT 无状态，客户端丢弃 token 即可
    }

    /**
     * 调用短信能力发送验证码，返回 mock/真实服务生成的验证码。
     */
    @Override
    public SmsCodeResponse sendSmsCode(SmsCodeRequest request) {
        SmsCodeResponse response = new SmsCodeResponse();
        response.setCode(smsAbility.sendCode(request.getPhone()));
        return response;
    }
}
