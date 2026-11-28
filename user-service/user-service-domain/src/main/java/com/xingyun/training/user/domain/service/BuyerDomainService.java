package com.xingyun.training.user.domain.service;

import com.xingyun.training.user.common.model.UserStatus;
import com.xingyun.training.user.domain.model.buyer.Buyer;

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
