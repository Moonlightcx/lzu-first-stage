package com.xingyun.training.user.domain.aggregate.account.repository;

import com.xingyun.training.user.common.domain.dto.PageResult;
import com.xingyun.training.user.common.enums.account.UserStatusEnum;
import com.xingyun.training.user.domain.aggregate.account.root.Account;

import java.util.Optional;

/**
 * <p> @description 账号仓储接口：按聚合读写。
 *
 * @author : 训练项目组
 * @date : 2026-11-28
 **/
public interface AccountRepository {
    /** findByAccount。 */

    Optional<Account> findByAccount(String account);
    /** 按 id 查询。 */

    Optional<Account> findById(Long id);
    /** 分页查询。 */

    PageResult<Account> page(int page, int size, String keyword, Integer status);
    /** 保存。 */

    Account save(Account account);
    /** 修改状态。 */

    void updateStatus(Long id, UserStatusEnum status);

    /**
     * 只更新密码 hash，避免整对象覆盖。
     */
    void updatePassword(Long id, String passwordHash);
    /** existsByAccount。 */

    boolean existsByAccount(String account);
}
