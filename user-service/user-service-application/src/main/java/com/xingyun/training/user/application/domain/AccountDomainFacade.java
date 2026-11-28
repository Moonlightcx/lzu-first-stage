package com.xingyun.training.user.application.domain;

import com.xingyun.training.user.common.api.PageResult;
import com.xingyun.training.user.common.model.UserStatus;
import com.xingyun.training.user.domain.model.account.Account;
import com.xingyun.training.user.domain.service.PasswordHasher;

/**
 * <p> @description 领域门面，编排领域能力。
 *
 * @author : 训练项目组
 * @date : 2026-11-28
 **/
public interface AccountDomainFacade {

    Account getByAccount(String account);

    Account getById(Long id);

    Account create(Account account);

    void updateStatus(Long id, UserStatus status);

    void changePassword(Long id, String oldPassword, String newPassword, PasswordHasher hasher);

    PageResult<Account> page(int page, int size, String keyword, Integer status);
}
