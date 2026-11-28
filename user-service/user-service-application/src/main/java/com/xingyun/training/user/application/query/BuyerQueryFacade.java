package com.xingyun.training.user.application.query;

import com.xingyun.training.user.client.response.BuyerResponse;
import com.xingyun.training.user.common.api.PageResult;

/**
 * <p> @description 读操作门面。
 *
 * @author : 训练项目组
 * @date : 2026-11-28
 **/
public interface BuyerQueryFacade {
    BuyerResponse me();

    BuyerResponse detail(Long buyerId);

    PageResult<BuyerResponse> page(int page, int size, String keyword, Integer status);
}
