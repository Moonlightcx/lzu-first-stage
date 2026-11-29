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
    /** 查询当前用户。 */
    BuyerResponse me();
    /** 查询详情。 */

    BuyerResponse detail(Long buyerId);
    /** 分页查询。 */

    PageResult<BuyerResponse> page(int page, int size, String keyword, Integer status);
}
