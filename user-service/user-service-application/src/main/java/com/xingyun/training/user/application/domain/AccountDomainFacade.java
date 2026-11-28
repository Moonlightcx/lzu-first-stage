package com.xingyun.training.user.application.domain;

import com.xingyun.training.user.common.api.PageResult;
import com.xingyun.training.user.common.model.UserStatus;
import com.xingyun.training.user.domain.model.account.Account;
import com.xingyun.training.user.domain.service.PasswordHasher;

public interface AccountDomainFacade {

    Account getByAccount(String account);

    Account getById(Long id);

    Account create(Account account);

    void updateStatus(Long id, UserStatus status);

    void changePassword(Long id, String oldPassword, String newPassword, PasswordHasher hasher);

    PageResult<Account> page(int page, int size, String keyword, Integer status);
}
