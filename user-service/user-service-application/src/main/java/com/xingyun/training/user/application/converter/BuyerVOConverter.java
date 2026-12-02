package com.xingyun.training.user.application.converter;

import com.xingyun.training.user.application.domain.response.buyer.BuyerResponseVO;
import com.xingyun.training.user.client.domain.response.buyer.BuyerResponse;
import org.mapstruct.Builder;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

/**
 * <p> @description 买家 Response -> ResponseVO 转换器。
 *
 * @author : 训练项目组
 * @date : 2026-11-29
 **/
@Mapper(builder = @Builder(disableBuilder = true))
public interface BuyerVOConverter {

    /** 静态转换器实例，直接通过 INSTANCE 使用，不交给 Spring 注入。 */
    BuyerVOConverter INSTANCE = Mappers.getMapper(BuyerVOConverter.class);

    /** 将买家响应 DTO 转换为买家响应 VO。 */
    BuyerResponseVO toVO(BuyerResponse response);
}
