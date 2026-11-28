package com.xingyun.training.user.application.cmd.impl;

import com.xingyun.training.user.application.cmd.SellerCmdFacade;
import com.xingyun.training.user.client.request.RegisterSellerRequest;
import com.xingyun.training.user.client.request.UpdateSellerRequest;
import com.xingyun.training.user.client.response.SellerResponse;
import org.springframework.stereotype.Service;

/**
 * <p> @description 写操作门面。
 *
 * @author : 训练项目组
 * @date : 2026-11-28
 **/
@Service
public class SellerCmdFacadeImpl implements SellerCmdFacade {

    @Override
    public SellerResponse register(RegisterSellerRequest request) {
        // TODO 第一周作业：参考 BuyerCmdFacadeImpl.register，创建账号（role=SELLER）+ 卖家
        throw new UnsupportedOperationException("TODO: 第一周作业 - 实现卖家注册");
    }

    @Override
    public SellerResponse update(Long sellerId, UpdateSellerRequest request) {
        // TODO 第一周作业：调用 SellerDomainFacade.update
        throw new UnsupportedOperationException("TODO: 第一周作业 - 实现卖家修改");
    }

    @Override
    public void updateStatus(Long sellerId, Integer status) {
        // TODO 第一周作业：调用 SellerDomainFacade.updateStatus
        throw new UnsupportedOperationException("TODO: 第一周作业 - 实现卖家启停");
    }
}
