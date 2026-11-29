package com.xingyun.training.user.domain.aggregate.buyer.root;

import com.xingyun.training.user.domain.aggregate.BaseEntity;
import com.xingyun.training.user.domain.aggregate.account.entity.AccountInfo;
import com.xingyun.training.user.domain.aggregate.buyer.entity.BuyerInfo;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * <p> @description 买家聚合根：BuyerInfo + 复用的 AccountInfo。
 *
 * @author : 训练项目组
 * @date : 2026-11-28
 **/
@Data
@EqualsAndHashCode(callSuper = true)
public class Buyer extends BaseEntity {

    /** 买家信息实体 */
    private BuyerInfo buyerInfo = new BuyerInfo();
    /** 账号信息实体，复用 Account 聚合的 AccountInfo */
    private AccountInfo accountInfo = new AccountInfo();
}
