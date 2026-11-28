package com.xingyun.training.user.domain.repository;

import com.xingyun.training.user.common.api.PageResult;
import com.xingyun.training.user.common.model.UserStatus;
import com.xingyun.training.user.domain.model.account.Account;

import java.util.Optional;

/**
 * <p> @description 账号仓储接口：按聚合读写。
 *
 * @author : 训练项目组
 * @date : 2026-11-28
 **/
public interface AccountRepository {

    Optional<Account> findByAccount(String account);

    Optional<Account> findById(Long id);

    PageResult<Account> page(int page, int size, String keyword, Integer status);

    Account save(Account account);

    void updateStatus(Long id, UserStatus status);

    /**
     * 只更新密码 hash，避免整对象覆盖。
     */
    void updatePassword(Long id, String passwordHash);

    boolean existsByAccount(String account);
}
