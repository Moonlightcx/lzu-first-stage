package com.xingyun.training.user.application.facade.query.impl;

import com.xingyun.training.user.application.converter.BuyerConverter;
import com.xingyun.training.user.application.facade.domain.BuyerDomainFacade;
import com.xingyun.training.user.application.facade.query.BuyerQueryFacade;
import com.xingyun.training.user.application.config.UserContextHolder;
import com.xingyun.training.user.client.domain.response.buyer.BuyerResponse;
import com.xingyun.training.user.common.exception.UserServiceErrorCode;
import com.xingyun.training.user.common.domain.dto.PageResult;
import com.xingyun.training.user.common.exception.BizException;
import com.xingyun.training.user.domain.aggregate.account.valueobject.UserContext;
import com.xingyun.training.user.domain.aggregate.buyer.root.Buyer;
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

    /** 查询当前用户。 */
    @Override
    public BuyerResponse me() {
        UserContext loginUser = UserContextHolder.get();
        if (loginUser == null) {
            throw new BizException(UserServiceErrorCode.UNAUTHORIZED);
        }
        return BuyerConverter.INSTANCE.toResponse(buyerDomainFacade.getByAccountId(loginUser.getAccountId()));
    }

    /** 查询详情。 */
    @Override
    public BuyerResponse detail(Long buyerId) {
        // TODO 第一周作业：参考 me()，调用 getById + Converter
        throw new BizException(UserServiceErrorCode.TODO_NOT_IMPLEMENTED);
    }

    /** 分页查询。 */
    @Override
    public PageResult<BuyerResponse> page(int page, int size, String keyword, Integer status) {
        // TODO 第一周作业：参考 AccountQueryFacadeImpl.page（实现后）
        throw new BizException(UserServiceErrorCode.TODO_NOT_IMPLEMENTED);
    }
}
