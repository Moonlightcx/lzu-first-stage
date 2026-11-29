package com.xingyun.training.user.domain.service;

import com.xingyun.training.user.common.exception.UserServiceErrorCode;
import com.xingyun.training.user.common.exception.BizException;
import com.xingyun.training.user.common.enums.account.UserStatusEnum;
import com.xingyun.training.user.common.enums.account.UserTypeEnum;
import com.xingyun.training.user.domain.aggregate.account.root.Account;
import com.xingyun.training.user.domain.aggregate.account.valueobject.Password;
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
        account.getAccountInfo().setAccount("buyer01");
        account.getAccountInfo().setPassword(Password.of(hasher.encode("123456")));
        account.getAccountInfo().setStatus(UserStatusEnum.ENABLED);
        account.getAccountInfo().setRole(UserTypeEnum.BUYER);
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
        assertEquals(UserServiceErrorCode.LOGIN_FAILED.getCode(), ex.getCode());
    }

    @Test
    void checkLoginDisabled() {
        Account account = account();
        account.getAccountInfo().setStatus(UserStatusEnum.DISABLED);
        BizException ex = assertThrows(BizException.class,
                () -> AccountDomainService.checkLogin(account, "123456", hasher));
        assertEquals(UserServiceErrorCode.ACCOUNT_DISABLED.getCode(), ex.getCode());
    }
}
