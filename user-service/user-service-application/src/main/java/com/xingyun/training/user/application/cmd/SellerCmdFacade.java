package com.xingyun.training.user.application.cmd;

import com.xingyun.training.user.client.request.RegisterSellerRequest;
import com.xingyun.training.user.client.request.UpdateSellerRequest;
import com.xingyun.training.user.client.response.SellerResponse;

public interface SellerCmdFacade {
    SellerResponse register(RegisterSellerRequest request);

    SellerResponse update(Long sellerId, UpdateSellerRequest request);

    void updateStatus(Long sellerId, Integer status);
}
