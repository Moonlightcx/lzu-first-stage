package com.xingyun.training.user.application.facade.domain.impl;

import com.xingyun.training.user.application.facade.domain.AccountDomainFacade;
import com.xingyun.training.user.common.exception.UserServiceErrorCode;
import com.xingyun.training.user.common.domain.dto.PageResult;
import com.xingyun.training.user.common.exception.BizException;
import com.xingyun.training.user.common.enums.account.UserStatusEnum;
import com.xingyun.training.user.domain.aggregate.account.root.Account;
import com.xingyun.training.user.domain.aggregate.account.repository.AccountRepository;
import com.xingyun.training.user.domain.service.AccountDomainService;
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

    /** getByAccount。 */
    @Override
    public Account getByAccount(String account) {
        return accountRepository.findByAccount(account).orElse(null);
    }

    /** 按 id 查询。 */
    @Override
    public Account getById(Long id) {
        return accountRepository.findById(id)
                .orElseThrow(() -> new BizException(UserServiceErrorCode.NOT_FOUND, "账号不存在"));
    }

    /** 创建。 */
    @Override
    public Account create(Account account) {
        return accountRepository.save(account);
    }

    /** 修改状态。 */
    @Override
    public void updateStatus(Long id, UserStatusEnum status) {
        getById(id);
        accountRepository.updateStatus(id, status);
    }

    /** 修改密码。 */
    @Override
    public void changePassword(Long id, String oldPassword, String newPassword, PasswordHasher hasher) {
        Account account = getById(id);
        // 原密码错误时返回明确的 PASSWORD_ERROR，而不是登录失败
        try {
            AccountDomainService.verifyPassword(account, oldPassword, hasher);
        } catch (BizException e) {
            throw new BizException(UserServiceErrorCode.PASSWORD_ERROR);
        }
        AccountDomainService.changePassword(account, newPassword, hasher);
        accountRepository.updatePassword(account.getId(), account.getAccountInfo().getPassword().getHash());
    }

    /** 分页查询。 */
    @Override
    public PageResult<Account> page(int page, int size, String keyword, Integer status) {
        return accountRepository.page(page, size, keyword, status);
    }
}
