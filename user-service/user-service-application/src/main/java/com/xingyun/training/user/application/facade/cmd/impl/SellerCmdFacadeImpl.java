package com.xingyun.training.user.application.facade.cmd.impl;

import com.xingyun.training.user.common.exception.BizException;
import com.xingyun.training.user.common.exception.UserServiceErrorCode;

import com.xingyun.training.user.application.facade.cmd.SellerCmdFacade;
import com.xingyun.training.user.client.domain.request.seller.RegisterSellerRequest;
import com.xingyun.training.user.client.domain.request.seller.UpdateSellerRequest;
import com.xingyun.training.user.client.domain.response.seller.SellerResponse;
import org.springframework.stereotype.Service;

/**
 * <p> @description 写操作门面。
 *
 * @author : 训练项目组
 * @date : 2026-11-28
 **/
@Service
public class SellerCmdFacadeImpl implements SellerCmdFacade {

    /** 注册。 */
    @Override
    public SellerResponse register(RegisterSellerRequest request) {
        // TODO 第一周作业：参考 BuyerCmdFacadeImpl.register，创建账号（role=SELLER）+ 卖家
        throw new BizException(UserServiceErrorCode.TODO_NOT_IMPLEMENTED);
    }

    /** 修改资料。 */
    @Override
    public SellerResponse update(Long sellerId, UpdateSellerRequest request) {
        // TODO 第一周作业：调用 SellerDomainFacade.update
        throw new BizException(UserServiceErrorCode.TODO_NOT_IMPLEMENTED);
    }

    /** 修改状态。 */
    @Override
    public void updateStatus(Long sellerId, Integer status) {
        // TODO 第一周作业：调用 SellerDomainFacade.updateStatus
        throw new BizException(UserServiceErrorCode.TODO_NOT_IMPLEMENTED);
    }
}
