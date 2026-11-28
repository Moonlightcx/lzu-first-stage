package com.xingyun.training.user.infrastructure.db.converter;

import com.xingyun.training.user.common.model.UserStatus;
import com.xingyun.training.user.domain.model.seller.Seller;
import com.xingyun.training.user.infrastructure.db.entity.SellerPO;

/**
 * <p> @description PO 转换器。
 *
 * @author : 训练项目组
 * @date : 2026-11-28
 **/
public final class SellerPOConverter {

    private SellerPOConverter() {
    }

    public static SellerPO toPO(Seller seller) {
        SellerPO po = new SellerPO();
        po.setId(seller.getId());
        po.setAccountId(seller.getAccountId());
        po.setName(seller.getName());
        po.setPhone(seller.getPhone());
        po.setShopName(seller.getShopName());
        po.setStatus(seller.getStatus() == null ? null : seller.getStatus().getCode());
        po.setCreatedAt(seller.getCreatedAt());
        po.setUpdatedAt(seller.getUpdatedAt());
        po.setVersion(seller.getVersion());
        return po;
    }

    public static Seller toDomain(SellerPO po) {
        Seller seller = new Seller();
        seller.setId(po.getId());
        seller.setAccountId(po.getAccountId());
        seller.setName(po.getName());
        seller.setPhone(po.getPhone());
        seller.setShopName(po.getShopName());
        seller.setStatus(UserStatus.from(po.getStatus()));
        seller.setCreatedAt(po.getCreatedAt());
        seller.setUpdatedAt(po.getUpdatedAt());
        seller.setVersion(po.getVersion());
        return seller;
    }
}
