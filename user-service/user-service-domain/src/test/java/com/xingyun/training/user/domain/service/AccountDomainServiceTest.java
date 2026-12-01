package com.xingyun.training.user.domain.service;

import com.xingyun.training.user.common.enums.account.UserStatusEnum;
import com.xingyun.training.user.common.enums.account.UserTypeEnum;
import com.xingyun.training.user.common.exception.BizException;
import com.xingyun.training.user.common.exception.UserServiceErrorCode;
import com.xingyun.training.user.domain.ability.AbilityConstants;
import com.xingyun.training.user.domain.ability.password.PasswordAbility;
import com.xingyun.training.user.domain.aggregate.account.root.Account;
import com.xingyun.training.user.domain.aggregate.account.valueobject.Password;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

/**
 * <p> @description 单元测试：AccountDomainServiceTest，按 given/when/then 组织。
 *
 * @author : 训练项目组
 * @date : 2026-11-28
 **/
class AccountDomainServiceTest {

    /** 测试用密码能力实现 */
    private final PasswordAbility passwordAbility = new PasswordAbility() {
        @Override
        public String provider() {
            return AbilityConstants.BCRYPT;
        }

        @Override
        public String encode(String raw) {
            return "hash:" + raw;
        }

        @Override
        public boolean matches(String raw, String hash) {
            return ("hash:" + raw).equals(hash);
        }
    };

    /**
     * 构造一个启用状态的买家账号。
     */
    private Account account() {
        Account account = new Account();
        account.setId(1L);
        account.getAccountInfo().setAccount("buyer01");
        account.getAccountInfo().setPassword(Password.of(passwordAbility.encode("123456")));
        account.getAccountInfo().setStatus(UserStatusEnum.ENABLED);
        account.getAccountInfo().setRole(UserTypeEnum.BUYER);
        return account;
    }

    @Test
    void normalizeTrimsAccount() {
        // given
        String account = " buyer01 ";

        // when
        String normalized = AccountDomainService.normalizeAccount(account);

        // then
        assertEquals("buyer01", normalized);
    }

    @Test
    void checkLoginSuccess() {
        // given
        Account account = account();

        // when / then
        assertDoesNotThrow(() -> AccountDomainService.checkLogin(account, "123456", passwordAbility));
    }

    @Test
    void checkLoginWrongPassword() {
        // given
        Account account = account();

        // when
        BizException ex = assertThrows(BizException.class,
                () -> AccountDomainService.checkLogin(account, "bad", passwordAbility));

        // then
        assertEquals(UserServiceErrorCode.LOGIN_FAILED.getCode(), ex.getCode());
    }

    @Test
    void checkLoginDisabled() {
        // given
        Account account = account();
        account.getAccountInfo().setStatus(UserStatusEnum.DISABLED);

        // when
        BizException ex = assertThrows(BizException.class,
                () -> AccountDomainService.checkLogin(account, "123456", passwordAbility));

        // then
        assertEquals(UserServiceErrorCode.ACCOUNT_DISABLED.getCode(), ex.getCode());
    }
}
