package com.xingyun.training.user.application.cmd;

import com.xingyun.training.user.client.request.RegisterBuyerRequest;
import com.xingyun.training.user.client.request.UpdateBuyerRequest;
import com.xingyun.training.user.client.response.BuyerResponse;

/**
 * <p> @description 写操作门面。
 *
 * @author : 训练项目组
 * @date : 2026-11-28
 **/
public interface BuyerCmdFacade {
    BuyerResponse register(RegisterBuyerRequest request);

    BuyerResponse update(Long buyerId, UpdateBuyerRequest request);

    void updateStatus(Long buyerId, Integer status);
}
