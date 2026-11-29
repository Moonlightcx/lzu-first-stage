package com.xingyun.training.user.application.converter;

import com.xingyun.training.user.application.domain.response.seller.SellerResponseVO;
import com.xingyun.training.user.client.domain.response.seller.SellerResponse;
import org.mapstruct.Mapper;

/**
 * <p> @description 卖家 Response -> ResponseVO 转换器。
 *
 * @author : 训练项目组
 * @date : 2026-11-29
 **/
@Mapper(componentModel = "spring")
public interface SellerVOConverter {
    /** 转换为 VO。 */

    SellerResponseVO toVO(SellerResponse response);
}
