package com.xingyun.training.user.application.converter;

import com.xingyun.training.user.application.domain.request.buyer.RegisterBuyerRequestVO;
import com.xingyun.training.user.application.domain.request.buyer.UpdateBuyerRequestVO;
import com.xingyun.training.user.application.domain.request.buyer.UpdateBuyerStatusRequestVO;
import com.xingyun.training.user.client.domain.request.buyer.RegisterBuyerRequest;
import com.xingyun.training.user.client.domain.request.buyer.UpdateBuyerRequest;
import com.xingyun.training.user.client.domain.request.account.UpdateStatusRequest;
import org.mapstruct.Mapper;

/**
 * <p> @description 买家 RequestVO -> Request 转换器。
 *
 * @author : 训练项目组
 * @date : 2026-11-29
 **/
@Mapper(componentModel = "spring")
public interface BuyerRequestConverter {
    /** 转换为 Request。 */

    RegisterBuyerRequest toRequest(RegisterBuyerRequestVO vo);
    /** 转换为 Request。 */

    UpdateBuyerRequest toRequest(UpdateBuyerRequestVO vo);
    /** 转换为 Request。 */

    UpdateStatusRequest toRequest(UpdateBuyerStatusRequestVO vo);
}
