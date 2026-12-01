package com.xingyun.training.user.application.facade.domain;

import com.xingyun.training.user.common.domain.dto.PageResult;
import com.xingyun.training.user.common.enums.account.UserStatusEnum;
import com.xingyun.training.user.domain.aggregate.account.root.Account;
import com.xingyun.training.user.domain.ability.password.PasswordAbility;

/**
 * <p> @description 领域门面，编排领域能力。
 *
 * @author : 训练项目组
 * @date : 2026-11-28
 **/
public interface AccountDomainFacade {
    /** getByAccount。 */

    Account getByAccount(String account);
    /** 按 id 查询。 */

    Account getById(Long id);
    /** 创建。 */

    Account create(Account account);
    /** 修改状态。 */

    void updateStatus(Long id, UserStatusEnum status);
    /** 修改密码。 */

    void changePassword(Long id, String oldPassword, String newPassword, PasswordAbility passwordAbility);
    /** 分页查询。 */

    PageResult<Account> page(int page, int size, String keyword, Integer status);
}
