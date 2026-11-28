package com.xingyun.training.user.infrastructure.db.converter;

import com.xingyun.training.user.common.model.UserStatus;
import com.xingyun.training.user.domain.model.buyer.Buyer;
import com.xingyun.training.user.infrastructure.db.entity.BuyerPO;

public final class BuyerPOConverter {

    private BuyerPOConverter() {
    }

    public static BuyerPO toPO(Buyer buyer) {
        BuyerPO po = new BuyerPO();
        po.setId(buyer.getId());
        po.setAccountId(buyer.getAccountId());
        po.setName(buyer.getName());
        po.setPhone(buyer.getPhone());
        po.setStatus(buyer.getStatus() == null ? null : buyer.getStatus().getCode());
        po.setCooperationStatus(buyer.getCooperationStatus());
        po.setCreatedAt(buyer.getCreatedAt());
        po.setUpdatedAt(buyer.getUpdatedAt());
        po.setVersion(buyer.getVersion());
        return po;
    }

    public static Buyer toDomain(BuyerPO po) {
        Buyer buyer = new Buyer();
        buyer.setId(po.getId());
        buyer.setAccountId(po.getAccountId());
        buyer.setName(po.getName());
        buyer.setPhone(po.getPhone());
        buyer.setStatus(UserStatus.from(po.getStatus()));
        buyer.setCooperationStatus(po.getCooperationStatus());
        buyer.setCreatedAt(po.getCreatedAt());
        buyer.setUpdatedAt(po.getUpdatedAt());
        buyer.setVersion(po.getVersion());
        return buyer;
    }
}
