package com.xingyun.training.user.domain.aggregate.seller.root;

import com.xingyun.training.user.domain.aggregate.BaseEntity;
import com.xingyun.training.user.domain.aggregate.account.entity.AccountInfo;
import com.xingyun.training.user.domain.aggregate.seller.entity.SellerInfo;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * <p> @description 卖家聚合根：SellerInfo + 复用的 AccountInfo。
 *
 * @author : 训练项目组
 * @date : 2026-11-28
 **/
@Data
@EqualsAndHashCode(callSuper = true)
public class Seller extends BaseEntity {

    /** 卖家信息实体 */
    private SellerInfo sellerInfo = new SellerInfo();
    /** 账号信息实体，复用 Account 聚合的 AccountInfo */
    private AccountInfo accountInfo = new AccountInfo();
}
