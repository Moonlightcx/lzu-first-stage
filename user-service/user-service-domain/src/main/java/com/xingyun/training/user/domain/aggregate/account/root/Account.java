package com.xingyun.training.user.domain.aggregate.account.root;

import com.xingyun.training.user.domain.aggregate.BaseEntity;
import com.xingyun.training.user.domain.aggregate.account.entity.AccountInfo;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * <p> @description 账号聚合根：持有可复用的 AccountInfo 实体。
 *
 * @author : 训练项目组
 * @date : 2026-11-28
 **/
@Data
@EqualsAndHashCode(callSuper = true)
public class Account extends BaseEntity {

    /** 账号信息实体，Buyer/Seller 聚合也会复用 */
    private AccountInfo accountInfo = new AccountInfo();
}
