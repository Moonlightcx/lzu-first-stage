package com.xingyun.training.user.application.converter;

import com.xingyun.training.user.application.domain.response.seller.SellerResponseVO;
import com.xingyun.training.user.client.domain.response.seller.SellerResponse;
import org.mapstruct.Builder;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

/**
 * <p> @description 卖家 Response -> ResponseVO 转换器。
 *
 * @author : 训练项目组
 * @date : 2026-11-29
 **/
@Mapper(builder = @Builder(disableBuilder = true))
public interface SellerVOConverter {

    /** 静态转换器实例，直接通过 INSTANCE 使用，不交给 Spring 注入。 */
    SellerVOConverter INSTANCE = Mappers.getMapper(SellerVOConverter.class);

    /** 将卖家响应 DTO 转换为卖家响应 VO。 */
    SellerResponseVO toVO(SellerResponse response);
}
