package com.xingyun.training.user.application.facade.cmd.impl;

import com.xingyun.training.user.application.converter.AccountConverter;
import com.xingyun.training.user.application.facade.cmd.impl.AccountCmdFacadeImpl;
import com.xingyun.training.user.application.facade.domain.AccountDomainFacade;
import com.xingyun.training.user.client.domain.request.account.LoginRequest;
import com.xingyun.training.user.client.domain.response.account.LoginResponse;
import com.xingyun.training.user.common.exception.UserServiceErrorCode;
import com.xingyun.training.user.common.exception.BizException;
import com.xingyun.training.user.domain.aggregate.account.valueobject.LoginUser;
import com.xingyun.training.user.common.enums.account.UserStatusEnum;
import com.xingyun.training.user.common.enums.account.UserTypeEnum;
import com.xingyun.training.user.domain.aggregate.account.root.Account;
import com.xingyun.training.user.domain.aggregate.account.valueobject.Password;
import com.xingyun.training.user.domain.service.PasswordHasher;
import com.xingyun.training.user.domain.ability.sms.SmsAbility;
import com.xingyun.training.user.domain.service.TokenService;
import org.mapstruct.factory.Mappers;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

/**
 * <p> @description 单元测试：AccountCmdFacadeImplTest。
 *
 * @author : 训练项目组
 * @date : 2026-11-28
 **/
class AccountCmdFacadeImplTest {

    private final AccountDomainFacade accountDomainFacade = mock(AccountDomainFacade.class);
    private final PasswordHasher passwordHasher = mock(PasswordHasher.class);
    private final TokenService tokenService = mock(TokenService.class);

    private final AccountConverter accountConverter = Mappers.getMapper(AccountConverter.class);
    private final SmsAbility smsAbility = mock(SmsAbility.class);

    private final AccountCmdFacadeImpl facade =
            new AccountCmdFacadeImpl(accountDomainFacade, passwordHasher, tokenService, accountConverter, smsAbility);

    private Account account() {
        Account account = new Account();
        account.setId(1L);
        account.getAccountInfo().setAccount("buyer01");
        account.getAccountInfo().setName("张三");
        account.getAccountInfo().setPassword(Password.of("hash"));
        account.getAccountInfo().setStatus(UserStatusEnum.ENABLED);
        account.getAccountInfo().setRole(UserTypeEnum.BUYER);
        return account;
    }

    @Test
    void loginSuccess() {
        when(accountDomainFacade.getByAccount("buyer01")).thenReturn(account());
        when(passwordHasher.matches("123456", "hash")).thenReturn(true);
        when(tokenService.issue(any(LoginUser.class))).thenReturn("token");

        LoginRequest request = new LoginRequest();
        request.setAccount("buyer01");
        request.setPassword("123456");

        LoginResponse response = facade.login(request);

        assertEquals("token", response.getToken());
        assertEquals(1L, response.getAccountId());
        assertEquals("BUYER", response.getRole());
    }

    @Test
    void loginWrongPassword() {
        when(accountDomainFacade.getByAccount("buyer01")).thenReturn(account());
        when(passwordHasher.matches("bad", "hash")).thenReturn(false);

        LoginRequest request = new LoginRequest();
        request.setAccount("buyer01");
        request.setPassword("bad");

        BizException ex = assertThrows(BizException.class, () -> facade.login(request));
        assertEquals(UserServiceErrorCode.LOGIN_FAILED.getCode(), ex.getCode());
    }

    @Test
    void loginAccountNotFound() {
        when(accountDomainFacade.getByAccount("nobody")).thenReturn(null);

        LoginRequest request = new LoginRequest();
        request.setAccount("nobody");
        request.setPassword("123456");

        BizException ex = assertThrows(BizException.class, () -> facade.login(request));
        assertEquals(UserServiceErrorCode.LOGIN_FAILED.getCode(), ex.getCode());
    }
}
