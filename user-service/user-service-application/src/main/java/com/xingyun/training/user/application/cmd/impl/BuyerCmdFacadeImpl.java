package com.xingyun.training.user.application.cmd.impl;

import com.xingyun.training.user.application.cmd.BuyerCmdFacade;
import com.xingyun.training.user.application.converter.BuyerConverter;
import com.xingyun.training.user.application.domain.AccountDomainFacade;
import com.xingyun.training.user.application.domain.BuyerDomainFacade;
import com.xingyun.training.user.client.request.RegisterBuyerRequest;
import com.xingyun.training.user.client.request.UpdateBuyerRequest;
import com.xingyun.training.user.client.response.BuyerResponse;
import com.xingyun.training.user.common.api.ErrorCode;
import com.xingyun.training.user.common.exception.BizException;
import com.xingyun.training.user.common.model.UserStatus;
import com.xingyun.training.user.common.model.UserType;
import com.xingyun.training.user.domain.model.account.Account;
import com.xingyun.training.user.domain.model.account.Password;
import com.xingyun.training.user.domain.model.buyer.Buyer;
import com.xingyun.training.user.domain.service.BuyerDomainService;
import com.xingyun.training.user.domain.service.PasswordHasher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * <p> @description 写操作门面。
 *
 * @author : 训练项目组
 * @date : 2026-11-28
 **/
@Service
public class BuyerCmdFacadeImpl implements BuyerCmdFacade {

    private final AccountDomainFacade accountDomainFacade;
    private final BuyerDomainFacade buyerDomainFacade;
    private final PasswordHasher passwordHasher;

    public BuyerCmdFacadeImpl(AccountDomainFacade accountDomainFacade,
                              BuyerDomainFacade buyerDomainFacade,
                              PasswordHasher passwordHasher) {
        this.accountDomainFacade = accountDomainFacade;
        this.buyerDomainFacade = buyerDomainFacade;
        this.passwordHasher = passwordHasher;
    }

    /**
     * 注册买家：同一事务内创建 account（BUYER）+ buyer。
     */
    @Override
    @Transactional
    public BuyerResponse register(RegisterBuyerRequest request) {
        if (accountDomainFacade.getByAccount(request.getAccount()) != null) {
            throw new BizException(ErrorCode.ACCOUNT_EXISTS);
        }

        Account account = new Account();
        account.setAccount(request.getAccount().trim());
        account.setPassword(Password.of(passwordHasher.encode(request.getPassword())));
        account.setName(request.getName());
        account.setPhone(request.getPhone());
        account.setStatus(UserStatus.ENABLED);
        account.setRole(UserType.BUYER);
        Account savedAccount = accountDomainFacade.create(account);

        Buyer buyer = BuyerDomainService.create(savedAccount.getId(), request.getName(), request.getPhone());
        Buyer savedBuyer = buyerDomainFacade.create(buyer);
        return BuyerConverter.toResponse(savedBuyer);
    }

    @Override
    public BuyerResponse update(Long buyerId, UpdateBuyerRequest request) {
        // TODO 第一周作业：参考 BuyerDomainFacade.update + Buyer.updateProfile
        throw new UnsupportedOperationException("TODO: 第一周作业 - 实现买家修改");
    }

    @Override
    public void updateStatus(Long buyerId, Integer status) {
        // TODO 第一周作业：参考 AccountCmdFacadeImpl.updateStatus
        throw new UnsupportedOperationException("TODO: 第一周作业 - 实现买家启停");
    }
}
