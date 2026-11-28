package com.xingyun.training.user.domain.service;

import com.xingyun.training.user.domain.model.seller.Seller;

/**
 * <p> @description 卖家领域服务：创建卖家（W1 作业）。
 *
 * @author : 训练项目组
 * @date : 2026-11-28
 **/
public final class SellerDomainService {

    private SellerDomainService() {
    }

    public static Seller create(Long accountId, String name, String phone, String shopName) {
        // TODO 第一周作业：实现卖家创建（status=ENABLED）
        throw new UnsupportedOperationException("TODO: 第一周作业 - 实现 SellerDomainService.create");
    }
}
