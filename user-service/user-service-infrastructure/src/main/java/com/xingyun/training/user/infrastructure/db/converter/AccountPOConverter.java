package com.xingyun.training.user.infrastructure.db.converter;

import com.xingyun.training.user.common.model.UserStatus;
import com.xingyun.training.user.common.model.UserType;
import com.xingyun.training.user.domain.model.account.Account;
import com.xingyun.training.user.domain.model.account.Password;
import com.xingyun.training.user.infrastructure.db.entity.AccountPO;

/**
 * <p> @description PO 转换器。
 *
 * @author : 训练项目组
 * @date : 2026-11-28
 **/
public final class AccountPOConverter {

    private AccountPOConverter() {
    }

    public static AccountPO toPO(Account account) {
        AccountPO po = new AccountPO();
        po.setId(account.getId());
        po.setAccount(account.getAccount());
        po.setPasswordHash(account.getPassword() == null ? null : account.getPassword().getHash());
        po.setName(account.getName());
        po.setPhone(account.getPhone());
        po.setStatus(account.getStatus() == null ? null : account.getStatus().getCode());
        po.setRole(account.getRole() == null ? null : account.getRole().name());
        po.setCreatedAt(account.getCreatedAt());
        po.setUpdatedAt(account.getUpdatedAt());
        po.setVersion(account.getVersion());
        return po;
    }

    public static Account toDomain(AccountPO po) {
        Account account = new Account();
        account.setId(po.getId());
        account.setAccount(po.getAccount());
        account.setPassword(Password.of(po.getPasswordHash()));
        account.setName(po.getName());
        account.setPhone(po.getPhone());
        account.setStatus(UserStatus.from(po.getStatus()));
        account.setRole(po.getRole() == null ? null : UserType.valueOf(po.getRole()));
        account.setCreatedAt(po.getCreatedAt());
        account.setUpdatedAt(po.getUpdatedAt());
        account.setVersion(po.getVersion());
        return account;
    }
}
