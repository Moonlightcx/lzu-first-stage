package com.xingyun.training.user.application.converter;

import com.xingyun.training.user.application.domain.response.buyer.BuyerResponseVO;
import com.xingyun.training.user.client.domain.response.buyer.BuyerResponse;
import org.mapstruct.Mapper;

/**
 * <p> @description 买家 Response -> ResponseVO 转换器。
 *
 * @author : 训练项目组
 * @date : 2026-11-29
 **/
@Mapper(componentModel = "spring")
public interface BuyerVOConverter {
    /** 转换为 VO。 */

    BuyerResponseVO toVO(BuyerResponse response);
}
