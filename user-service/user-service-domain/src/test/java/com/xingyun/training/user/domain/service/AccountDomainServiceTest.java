package com.xingyun.training.user.domain.service;

import com.xingyun.training.user.common.api.ErrorCode;
import com.xingyun.training.user.common.exception.BizException;
import com.xingyun.training.user.common.model.UserStatus;
import com.xingyun.training.user.common.model.UserType;
import com.xingyun.training.user.domain.model.account.Account;
import com.xingyun.training.user.domain.model.account.Password;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

/**
 * <p> @description 单元测试：AccountDomainServiceTest。
 *
 * @author : 训练项目组
 * @date : 2026-11-28
 **/
class AccountDomainServiceTest {

    private final PasswordHasher hasher = new PasswordHasher() {
        @Override
        public String encode(String raw) {
            return "hash:" + raw;
        }

        @Override
        public boolean matches(String raw, String hash) {
            return ("hash:" + raw).equals(hash);
        }
    };

    private Account account() {
        Account account = new Account();
        account.setId(1L);
        account.setAccount("buyer01");
        account.setPassword(Password.of(hasher.encode("123456")));
        account.setStatus(UserStatus.ENABLED);
        account.setRole(UserType.BUYER);
        return account;
    }

    @Test
    void normalizeTrimsAccount() {
        assertEquals("buyer01", AccountDomainService.normalizeAccount(" buyer01 "));
    }

    @Test
    void checkLoginSuccess() {
        AccountDomainService.checkLogin(account(), "123456", hasher);
    }

    @Test
    void checkLoginWrongPassword() {
        BizException ex = assertThrows(BizException.class,
                () -> AccountDomainService.checkLogin(account(), "bad", hasher));
        assertEquals(ErrorCode.LOGIN_FAILED.getCode(), ex.getCode());
    }

    @Test
    void checkLoginDisabled() {
        Account account = account();
        account.setStatus(UserStatus.DISABLED);
        BizException ex = assertThrows(BizException.class,
                () -> AccountDomainService.checkLogin(account, "123456", hasher));
        assertEquals(ErrorCode.ACCOUNT_DISABLED.getCode(), ex.getCode());
    }
}
