package com.xingyun.training.user.domain.service;

import com.xingyun.training.user.common.api.ErrorCode;
import com.xingyun.training.user.common.exception.BizException;
import com.xingyun.training.user.domain.model.account.Account;

/**
 * <p> @description 账号领域服务：账号规范化、登录校验。
 *
 * @author : 训练项目组
 * @date : 2026-11-28
 **/
public final class AccountDomainService {

    private AccountDomainService() {
    }

    /**
     * 账号去空格；空账号直接拒绝。
     */
    public static String normalizeAccount(String account) {
        if (account == null || account.isBlank()) {
            throw new BizException(ErrorCode.PARAM_ERROR, "账号不能为空");
        }
        return account.trim();
    }

    /**
     * 登录统一校验：账号存在、启用、密码正确。
     */
    public static void checkLogin(Account account, String rawPassword, PasswordHasher hasher) {
        if (account == null) {
            throw new BizException(ErrorCode.LOGIN_FAILED);
        }
        account.assertEnabled();
        account.verifyPassword(rawPassword, hasher);
    }
}
