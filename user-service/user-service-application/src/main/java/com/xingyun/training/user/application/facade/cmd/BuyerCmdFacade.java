package com.xingyun.training.user.application.facade.cmd;

import com.xingyun.training.user.client.domain.request.buyer.RegisterBuyerRequest;
import com.xingyun.training.user.client.domain.request.buyer.UpdateBuyerRequest;
import com.xingyun.training.user.client.domain.response.buyer.BuyerResponse;

/**
 * <p> @description 写操作门面。
 *
 * @author : 训练项目组
 * @date : 2026-11-28
 **/
public interface BuyerCmdFacade {

    /** 注册买家账号与买家档案。 */
    BuyerResponse register(RegisterBuyerRequest request);

    /** 修改买家资料。 */
    BuyerResponse update(Long buyerId, UpdateBuyerRequest request);

    /** 修改买家启用状态。 */
    void updateStatus(Long buyerId, Integer status);
}
