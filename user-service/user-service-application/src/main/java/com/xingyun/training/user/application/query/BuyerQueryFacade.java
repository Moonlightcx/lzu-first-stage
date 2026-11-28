package com.xingyun.training.user.application.query;

import com.xingyun.training.user.client.response.BuyerResponse;
import com.xingyun.training.user.common.api.PageResult;

public interface BuyerQueryFacade {
    BuyerResponse me();

    BuyerResponse detail(Long buyerId);

    PageResult<BuyerResponse> page(int page, int size, String keyword, Integer status);
}
