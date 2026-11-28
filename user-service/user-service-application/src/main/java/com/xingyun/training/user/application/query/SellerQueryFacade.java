package com.xingyun.training.user.application.query;

import com.xingyun.training.user.client.response.SellerResponse;
import com.xingyun.training.user.common.api.PageResult;

public interface SellerQueryFacade {
    SellerResponse me();

    SellerResponse detail(Long sellerId);

    PageResult<SellerResponse> page(int page, int size, String keyword, Integer status);
}
