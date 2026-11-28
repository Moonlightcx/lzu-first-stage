package com.xingyun.training.user.application.cmd;

import com.xingyun.training.user.client.request.RegisterBuyerRequest;
import com.xingyun.training.user.client.request.UpdateBuyerRequest;
import com.xingyun.training.user.client.response.BuyerResponse;

public interface BuyerCmdFacade {
    BuyerResponse register(RegisterBuyerRequest request);

    BuyerResponse update(Long buyerId, UpdateBuyerRequest request);

    void updateStatus(Long buyerId, Integer status);
}
