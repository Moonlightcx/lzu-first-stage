package com.xingyun.training.user.application.facade.query;

import com.xingyun.training.user.client.domain.response.buyer.BuyerResponse;
import com.xingyun.training.user.common.domain.dto.PageResult;

/**
 * <p> @description 读操作门面。
 *
 * @author : 训练项目组
 * @date : 2026-11-28
 **/
public interface BuyerQueryFacade {

    /** 按买家 id 查询买家详情。 */
    BuyerResponse detail(Long buyerId);

    /** 分页查询买家列表。 */
    PageResult<BuyerResponse> page(int page, int size, String keyword, Integer status);
}
