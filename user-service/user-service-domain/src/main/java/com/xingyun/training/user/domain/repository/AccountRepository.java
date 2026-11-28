package com.xingyun.training.user.domain.repository;

import com.xingyun.training.user.common.api.PageResult;
import com.xingyun.training.user.common.model.UserStatus;
import com.xingyun.training.user.domain.model.account.Account;

import java.util.Optional;

public interface AccountRepository {

    Optional<Account> findByAccount(String account);

    Optional<Account> findById(Long id);

    PageResult<Account> page(int page, int size, String keyword, Integer status);

    Account save(Account account);

    void updateStatus(Long id, UserStatus status);

    boolean existsByAccount(String account);
}
