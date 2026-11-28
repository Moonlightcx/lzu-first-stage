package com.xingyun.training.user.domain.service;

import com.xingyun.training.user.common.model.UserStatus;
import com.xingyun.training.user.domain.model.buyer.Buyer;

/**
 * <p> @description 买家领域服务：创建买家默认值。
 *
 * @author : 训练项目组
 * @date : 2026-11-28
 **/
public final class BuyerDomainService {

    private BuyerDomainService() {
    }

    public static Buyer create(Long accountId, String name, String phone) {
        Buyer buyer = new Buyer();
        buyer.setAccountId(accountId);
        buyer.setName(name);
        buyer.setPhone(phone);
        buyer.setStatus(UserStatus.ENABLED);
        buyer.setCooperationStatus(1);
        return buyer;
    }
}
