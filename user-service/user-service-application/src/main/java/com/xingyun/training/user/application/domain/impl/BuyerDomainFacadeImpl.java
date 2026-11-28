package com.xingyun.training.user.application.domain.impl;

import com.xingyun.training.user.application.domain.BuyerDomainFacade;
import com.xingyun.training.user.common.api.ErrorCode;
import com.xingyun.training.user.common.api.PageResult;
import com.xingyun.training.user.common.exception.BizException;
import com.xingyun.training.user.common.model.UserStatus;
import com.xingyun.training.user.domain.model.buyer.Buyer;
import com.xingyun.training.user.domain.repository.BuyerRepository;
import org.springframework.stereotype.Service;

import java.util.function.Consumer;

@Service
public class BuyerDomainFacadeImpl implements BuyerDomainFacade {

    private final BuyerRepository buyerRepository;

    public BuyerDomainFacadeImpl(BuyerRepository buyerRepository) {
        this.buyerRepository = buyerRepository;
    }

    @Override
    public Buyer create(Buyer buyer) {
        return buyerRepository.save(buyer);
    }

    @Override
    public Buyer getById(Long id) {
        return buyerRepository.findById(id)
                .orElseThrow(() -> new BizException(ErrorCode.BUYER_NOT_FOUND));
    }

    @Override
    public Buyer getByAccountId(Long accountId) {
        return buyerRepository.findByAccountId(accountId)
                .orElseThrow(() -> new BizException(ErrorCode.BUYER_NOT_FOUND));
    }

    @Override
    public void update(Long id, Consumer<Buyer> consumer) {
        buyerRepository.update(id, consumer);
    }

    @Override
    public void updateStatus(Long id, UserStatus status) {
        getById(id);
        buyerRepository.updateStatus(id, status);
    }

    @Override
    public PageResult<Buyer> page(int page, int size, String keyword, Integer status) {
        return buyerRepository.page(page, size, keyword, status);
    }
}
