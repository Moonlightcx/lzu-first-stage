package com.xingyun.training.user.application.query.impl;

import com.xingyun.training.user.application.converter.BuyerConverter;
import com.xingyun.training.user.application.domain.BuyerDomainFacade;
import com.xingyun.training.user.application.query.BuyerQueryFacade;
import com.xingyun.training.user.application.security.UserContext;
import com.xingyun.training.user.client.response.BuyerResponse;
import com.xingyun.training.user.common.api.ErrorCode;
import com.xingyun.training.user.common.api.PageResult;
import com.xingyun.training.user.common.exception.BizException;
import com.xingyun.training.user.common.model.LoginUser;
import com.xingyun.training.user.domain.model.buyer.Buyer;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * <p> @description 读操作门面。
 *
 * @author : 训练项目组
 * @date : 2026-11-28
 **/
@Service
public class BuyerQueryFacadeImpl implements BuyerQueryFacade {

    private final BuyerDomainFacade buyerDomainFacade;

    public BuyerQueryFacadeImpl(BuyerDomainFacade buyerDomainFacade) {
        this.buyerDomainFacade = buyerDomainFacade;
    }

    @Override
    public BuyerResponse me() {
        LoginUser loginUser = UserContext.get();
        if (loginUser == null) {
            throw new BizException(ErrorCode.UNAUTHORIZED);
        }
        return BuyerConverter.toResponse(buyerDomainFacade.getByAccountId(loginUser.getAccountId()));
    }

    @Override
    public BuyerResponse detail(Long buyerId) {
        // TODO 第一周作业：参考 me()，调用 getById + Converter
        throw new UnsupportedOperationException("TODO: 第一周作业 - 实现买家详情");
    }

    @Override
    public PageResult<BuyerResponse> page(int page, int size, String keyword, Integer status) {
        // TODO 第一周作业：参考 AccountQueryFacadeImpl.page（实现后）
        throw new UnsupportedOperationException("TODO: 第一周作业 - 实现买家分页");
    }
}
