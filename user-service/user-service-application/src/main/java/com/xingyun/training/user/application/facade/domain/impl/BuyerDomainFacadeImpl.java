package com.xingyun.training.user.application.facade.domain.impl;

import com.xingyun.training.user.application.facade.domain.BuyerDomainFacade;
import com.xingyun.training.user.common.exception.UserServiceErrorCode;
import com.xingyun.training.user.common.domain.dto.PageResult;
import com.xingyun.training.user.common.exception.BizException;
import com.xingyun.training.user.common.enums.account.UserStatusEnum;
import com.xingyun.training.user.domain.aggregate.account.repository.AccountRepository;
import com.xingyun.training.user.domain.aggregate.buyer.root.Buyer;
import com.xingyun.training.user.domain.aggregate.buyer.repository.BuyerRepository;
import org.springframework.stereotype.Service;

import java.util.function.Consumer;

/**
 * <p> @description 领域门面，编排领域能力。
 *
 * @author : 训练项目组
 * @date : 2026-11-28
 **/
@Service
public class BuyerDomainFacadeImpl implements BuyerDomainFacade {

    private final BuyerRepository buyerRepository;
    private final AccountRepository accountRepository;

    public BuyerDomainFacadeImpl(BuyerRepository buyerRepository, AccountRepository accountRepository) {
        this.buyerRepository = buyerRepository;
        this.accountRepository = accountRepository;
    }

    /** 创建。 */
    @Override
    public Buyer create(Buyer buyer) {
        return buyerRepository.save(buyer);
    }

    /** 按 id 查询。 */
    @Override
    public Buyer getById(Long id) {
        Buyer buyer = buyerRepository.findById(id)
                .orElseThrow(() -> new BizException(UserServiceErrorCode.BUYER_NOT_FOUND));
        enrich(buyer);
        return buyer;
    }

    /** 按账号 id 查询。 */
    @Override
    public Buyer getByAccountId(Long accountId) {
        Buyer buyer = buyerRepository.findByAccountId(accountId)
                .orElseThrow(() -> new BizException(UserServiceErrorCode.BUYER_NOT_FOUND));
        enrich(buyer);
        return buyer;
    }

    /** 修改资料。 */
    @Override
    public void update(Long id, Consumer<Buyer> consumer) {
        buyerRepository.update(id, consumer);
    }

    /** 修改状态。 */
    @Override
    public void updateStatus(Long id, UserStatusEnum status) {
        getById(id);
        buyerRepository.updateStatus(id, status);
    }

    /** 分页查询。 */
    @Override
    public PageResult<Buyer> page(int page, int size, String keyword, Integer status) {
        PageResult<Buyer> result = buyerRepository.page(page, size, keyword, status);
        result.getList().forEach(this::enrich);
        return result;
    }

    /**
     * 复用 AccountInfo：买家查询时把完整账号信息挂回聚合根。
     */
    private void enrich(Buyer buyer) {
        Long accountId = buyer.getAccountInfo() == null ? null : buyer.getAccountInfo().getAccountId();
        if (accountId == null) {
            return;
        }
        accountRepository.findById(accountId)
                .map(account -> account.getAccountInfo())
                .ifPresent(buyer::setAccountInfo);
    }
}
