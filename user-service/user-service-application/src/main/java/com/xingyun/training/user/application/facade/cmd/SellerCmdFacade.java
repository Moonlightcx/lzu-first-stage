package com.xingyun.training.user.application.facade.cmd;

import com.xingyun.training.user.client.domain.request.seller.RegisterSellerRequest;
import com.xingyun.training.user.client.domain.request.seller.UpdateSellerRequest;
import com.xingyun.training.user.client.domain.response.seller.SellerResponse;

/**
 * <p> @description 写操作门面。
 *
 * @author : 训练项目组
 * @date : 2026-11-28
 **/
public interface SellerCmdFacade {
    /** 注册。 */
    SellerResponse register(RegisterSellerRequest request);
    /** 修改资料。 */

    SellerResponse update(Long sellerId, UpdateSellerRequest request);
    /** 修改状态。 */

    void updateStatus(Long sellerId, Integer status);
}
