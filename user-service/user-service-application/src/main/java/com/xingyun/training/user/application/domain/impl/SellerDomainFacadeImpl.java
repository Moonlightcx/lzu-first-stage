package com.xingyun.training.user.application.domain.impl;

import com.xingyun.training.user.application.domain.SellerDomainFacade;
import com.xingyun.training.user.common.api.PageResult;
import com.xingyun.training.user.common.model.UserStatus;
import com.xingyun.training.user.domain.model.seller.Seller;
import org.springframework.stereotype.Service;

import java.util.function.Consumer;

/**
 * <p> @description 领域门面，编排领域能力。
 *
 * @author : 训练项目组
 * @date : 2026-11-28
 **/
@Service
public class SellerDomainFacadeImpl implements SellerDomainFacade {

    @Override
    public Seller create(Seller seller) {
        // TODO 第一周作业：调用 SellerRepository.save
        throw new UnsupportedOperationException("TODO: 第一周作业 - 实现 SellerDomainFacade.create");
    }

    @Override
    public Seller getById(Long id) {
        // TODO 第一周作业：调用 SellerRepository.findById，找不到抛 SELLER_NOT_FOUND
        throw new UnsupportedOperationException("TODO: 第一周作业 - 实现 SellerDomainFacade.getById");
    }

    @Override
    public Seller getByAccountId(Long accountId) {
        // TODO 第一周作业：调用 SellerRepository.findByAccountId
        throw new UnsupportedOperationException("TODO: 第一周作业 - 实现 SellerDomainFacade.getByAccountId");
    }

    @Override
    public void update(Long id, Consumer<Seller> consumer) {
        // TODO 第一周作业：调用 SellerRepository.update
        throw new UnsupportedOperationException("TODO: 第一周作业 - 实现 SellerDomainFacade.update");
    }

    @Override
    public void updateStatus(Long id, UserStatus status) {
        // TODO 第一周作业：调用 SellerRepository.updateStatus
        throw new UnsupportedOperationException("TODO: 第一周作业 - 实现 SellerDomainFacade.updateStatus");
    }

    @Override
    public PageResult<Seller> page(int page, int size, String keyword, Integer status) {
        // TODO 第一周作业：调用 SellerRepository.page
        throw new UnsupportedOperationException("TODO: 第一周作业 - 实现 SellerDomainFacade.page");
    }
}
