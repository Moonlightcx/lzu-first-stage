package com.xingyun.training.user.application.converter;

import com.xingyun.training.user.application.domain.request.buyer.RegisterBuyerRequestVO;
import com.xingyun.training.user.application.domain.request.buyer.UpdateBuyerRequestVO;
import com.xingyun.training.user.application.domain.request.buyer.UpdateBuyerStatusRequestVO;
import com.xingyun.training.user.client.domain.request.buyer.RegisterBuyerRequest;
import com.xingyun.training.user.client.domain.request.buyer.UpdateBuyerRequest;
import com.xingyun.training.user.client.domain.request.account.UpdateStatusRequest;
import org.mapstruct.Builder;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

/**
 * <p> @description 买家 RequestVO -> Request 转换器。
 *
 * @author : 训练项目组
 * @date : 2026-11-29
 **/
@Mapper(builder = @Builder(disableBuilder = true))
public interface BuyerRequestConverter {

    /** 静态转换器实例，直接通过 INSTANCE 使用，不交给 Spring 注入。 */
    BuyerRequestConverter INSTANCE = Mappers.getMapper(BuyerRequestConverter.class);

    /** 将买家注册 VO 转换为买家注册请求 DTO。 */
    RegisterBuyerRequest toRequest(RegisterBuyerRequestVO vo);

    /** 将修改买家 VO 转换为修改买家请求 DTO。 */
    UpdateBuyerRequest toRequest(UpdateBuyerRequestVO vo);

    /** 将买家启停 VO 转换为启停请求 DTO。 */
    UpdateStatusRequest toRequest(UpdateBuyerStatusRequestVO vo);
}
