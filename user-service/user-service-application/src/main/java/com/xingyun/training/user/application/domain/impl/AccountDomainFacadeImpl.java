package com.xingyun.training.user.application.domain.impl;

import com.xingyun.training.user.application.domain.AccountDomainFacade;
import com.xingyun.training.user.common.api.ErrorCode;
import com.xingyun.training.user.common.api.PageResult;
import com.xingyun.training.user.common.exception.BizException;
import com.xingyun.training.user.common.model.UserStatus;
import com.xingyun.training.user.domain.model.account.Account;
import com.xingyun.training.user.domain.repository.AccountRepository;
import com.xingyun.training.user.domain.service.PasswordHasher;
import org.springframework.stereotype.Service;

/**
 * <p> @description 领域门面，编排领域能力。
 *
 * @author : 训练项目组
 * @date : 2026-11-28
 **/
@Service
public class AccountDomainFacadeImpl implements AccountDomainFacade {

    private final AccountRepository accountRepository;

    public AccountDomainFacadeImpl(AccountRepository accountRepository) {
        this.accountRepository = accountRepository;
    }

    @Override
    public Account getByAccount(String account) {
        return accountRepository.findByAccount(account).orElse(null);
    }

    @Override
    public Account getById(Long id) {
        return accountRepository.findById(id)
                .orElseThrow(() -> new BizException(ErrorCode.NOT_FOUND, "账号不存在"));
    }

    @Override
    public Account create(Account account) {
        return accountRepository.save(account);
    }

    @Override
    public void updateStatus(Long id, UserStatus status) {
        getById(id);
        accountRepository.updateStatus(id, status);
    }

    @Override
    public void changePassword(Long id, String oldPassword, String newPassword, PasswordHasher hasher) {
        Account account = getById(id);
        // 原密码错误时返回明确的 PASSWORD_ERROR，而不是登录失败
        try {
            account.verifyPassword(oldPassword, hasher);
        } catch (BizException e) {
            throw new BizException(ErrorCode.PASSWORD_ERROR);
        }
        account.changePassword(newPassword, hasher);
        accountRepository.updatePassword(account.getId(), account.getPassword().getHash());
    }

    @Override
    public PageResult<Account> page(int page, int size, String keyword, Integer status) {
        return accountRepository.page(page, size, keyword, status);
    }
}
