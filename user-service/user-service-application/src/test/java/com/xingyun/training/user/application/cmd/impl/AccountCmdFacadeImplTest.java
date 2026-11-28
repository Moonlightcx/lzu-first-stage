package com.xingyun.training.user.application.cmd.impl;

import com.xingyun.training.user.application.domain.AccountDomainFacade;
import com.xingyun.training.user.client.request.LoginRequest;
import com.xingyun.training.user.client.response.LoginResponse;
import com.xingyun.training.user.common.api.ErrorCode;
import com.xingyun.training.user.common.exception.BizException;
import com.xingyun.training.user.common.model.LoginUser;
import com.xingyun.training.user.common.model.UserStatus;
import com.xingyun.training.user.common.model.UserType;
import com.xingyun.training.user.domain.model.account.Account;
import com.xingyun.training.user.domain.model.account.Password;
import com.xingyun.training.user.domain.service.PasswordHasher;
import com.xingyun.training.user.domain.service.TokenService;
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

    private final AccountCmdFacadeImpl facade =
            new AccountCmdFacadeImpl(accountDomainFacade, passwordHasher, tokenService);

    private Account account() {
        Account account = new Account();
        account.setId(1L);
        account.setAccount("buyer01");
        account.setName("张三");
        account.setPassword(Password.of("hash"));
        account.setStatus(UserStatus.ENABLED);
        account.setRole(UserType.BUYER);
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
        assertEquals(ErrorCode.LOGIN_FAILED.getCode(), ex.getCode());
    }

    @Test
    void loginAccountNotFound() {
        when(accountDomainFacade.getByAccount("nobody")).thenReturn(null);

        LoginRequest request = new LoginRequest();
        request.setAccount("nobody");
        request.setPassword("123456");

        BizException ex = assertThrows(BizException.class, () -> facade.login(request));
        assertEquals(ErrorCode.LOGIN_FAILED.getCode(), ex.getCode());
    }
}
