package com.xingyun.training.user.domain.service;

import com.xingyun.training.user.common.api.ErrorCode;
import com.xingyun.training.user.common.exception.BizException;
import com.xingyun.training.user.domain.model.account.Account;

public final class AccountDomainService {

    private AccountDomainService() {
    }

    public static String normalizeAccount(String account) {
        if (account == null || account.isBlank()) {
            throw new BizException(ErrorCode.PARAM_ERROR, "账号不能为空");
        }
        return account.trim();
    }

    public static void checkLogin(Account account, String rawPassword, PasswordHasher hasher) {
        if (account == null) {
            throw new BizException(ErrorCode.LOGIN_FAILED);
        }
        account.assertEnabled();
        account.verifyPassword(rawPassword, hasher);
    }
}
