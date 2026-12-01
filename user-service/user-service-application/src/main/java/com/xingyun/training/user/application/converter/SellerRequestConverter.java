package com.xingyun.training.user.application.converter;

import com.xingyun.training.user.application.domain.request.seller.RegisterSellerRequestVO;
import com.xingyun.training.user.application.domain.request.seller.UpdateSellerRequestVO;
import com.xingyun.training.user.application.domain.request.seller.UpdateSellerStatusRequestVO;
import com.xingyun.training.user.client.domain.request.account.UpdateStatusRequest;
import com.xingyun.training.user.client.domain.request.seller.RegisterSellerRequest;
import com.xingyun.training.user.client.domain.request.seller.UpdateSellerRequest;
import org.mapstruct.Builder;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

/**
 * <p> @description 卖家 RequestVO -> Request 转换器。
 *
 * @author : 训练项目组
 * @date : 2026-11-29
 **/
@Mapper(builder = @Builder(disableBuilder = true))
public interface SellerRequestConverter {

    /** 静态转换器实例，直接通过 INSTANCE 使用，不交给 Spring 注入。 */
    SellerRequestConverter INSTANCE = Mappers.getMapper(SellerRequestConverter.class);

    /** 转换为 Request。 */

    RegisterSellerRequest toRequest(RegisterSellerRequestVO vo);
    /** 转换为 Request。 */

    UpdateSellerRequest toRequest(UpdateSellerRequestVO vo);
    /** 转换为 Request。 */

    UpdateStatusRequest toRequest(UpdateSellerStatusRequestVO vo);
}
