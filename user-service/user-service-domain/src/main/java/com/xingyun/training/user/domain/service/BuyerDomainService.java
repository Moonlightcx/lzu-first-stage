package com.xingyun.training.user.domain.service;

import com.xingyun.training.user.common.enums.account.UserStatusEnum;
import com.xingyun.training.user.common.enums.buyer.CooperationStatusEnum;
import com.xingyun.training.user.common.exception.BizException;
import com.xingyun.training.user.common.exception.UserServiceErrorCode;
import com.xingyun.training.user.domain.aggregate.account.root.Account;
import com.xingyun.training.user.domain.aggregate.buyer.root.Buyer;

/**
 * <p> @description 买家领域服务：创建、启停校验、资料修改（充血方法集中在这里）。
 *
 * @author : 训练项目组
 * @date : 2026-11-28
 **/
public final class BuyerDomainService {

    private BuyerDomainService() {
    }

    /**
     * 创建买家：BuyerInfo 放买家字段，AccountInfo 直接复用账号聚合的实体。
     */
    public static Buyer create(Account account, String name, String phone) {
        Buyer buyer = new Buyer();
        buyer.setAccountInfo(account.getAccountInfo());
        buyer.getBuyerInfo().setName(name);
        buyer.getBuyerInfo().setPhone(phone);
        buyer.getBuyerInfo().setStatus(UserStatusEnum.ENABLED);
        buyer.getBuyerInfo().setCooperationStatus(CooperationStatusEnum.IN_PROGRESS.getCode());
        return buyer;
    }

    /**
     * 禁用买家不允许下单。
     */
    public static void assertEnabled(Buyer buyer) {
        if (buyer.getBuyerInfo().getStatus() == UserStatusEnum.DISABLED) {
            throw new BizException(UserServiceErrorCode.BUYER_DISABLED);
        }
    }

    /**
     * 只更新传入的字段，null 表示不修改。
     */
    public static void updateProfile(Buyer buyer, String name, String phone, Integer cooperationStatus) {
        if (name != null && !name.isBlank()) {
            buyer.getBuyerInfo().setName(name);
        }
        if (phone != null && !phone.isBlank()) {
            buyer.getBuyerInfo().setPhone(phone);
        }
        if (cooperationStatus != null) {
            buyer.getBuyerInfo().setCooperationStatus(CooperationStatusEnum.from(cooperationStatus).getCode());
        }
    }
}
