package com.xingyun.training.user.application.converter;

import com.xingyun.training.user.client.domain.response.buyer.BuyerResponse;
import com.xingyun.training.user.common.domain.dto.buyer.BuyerDTO;
import com.xingyun.training.user.common.util.MaskUtil;
import com.xingyun.training.user.domain.aggregate.buyer.entity.BuyerInfo;
import com.xingyun.training.user.domain.aggregate.buyer.root.Buyer;
import org.mapstruct.AfterMapping;
import org.mapstruct.Builder;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;
import org.mapstruct.MappingTarget;

/**
 * <p> @description 买家对象转换器：Domain -> DTO/Response，手机号脱敏。
 *
 * @author : 训练项目组
 * @date : 2026-11-29
 **/
@Mapper(builder = @Builder(disableBuilder = true))
public interface BuyerConverter {

    /** 静态转换器实例，直接通过 INSTANCE 使用，不交给 Spring 注入。 */
    BuyerConverter INSTANCE = Mappers.getMapper(BuyerConverter.class);

    /** 将买家聚合转换为对外响应对象（手机号脱敏）。 */
    @Mapping(target = "buyerId", source = "id")
    @Mapping(target = "accountId", source = "accountInfo.accountId")
    @Mapping(target = "name", source = "buyerInfo.name")
    @Mapping(target = "phone", ignore = true)
    @Mapping(target = "status", ignore = true)
    @Mapping(target = "cooperationStatus", source = "buyerInfo.cooperationStatus")
    BuyerResponse toResponse(Buyer buyer);

    /** 将买家聚合转换为内部传输对象（手机号脱敏）。 */
    @Mapping(target = "buyerId", source = "id")
    @Mapping(target = "accountId", source = "accountInfo.accountId")
    @Mapping(target = "name", source = "buyerInfo.name")
    @Mapping(target = "phone", ignore = true)
    @Mapping(target = "status", ignore = true)
    @Mapping(target = "cooperationStatus", source = "buyerInfo.cooperationStatus")
    BuyerDTO toDTO(Buyer buyer);

    /** 补齐 Response 的脱敏/枚举字段。 */
    @AfterMapping
    default void fillResponse(Buyer buyer, @MappingTarget BuyerResponse response) {
        BuyerInfo info = buyer.getBuyerInfo();
        if (info != null) {
            response.setPhone(MaskUtil.maskPhone(info.getPhone()));
            response.setStatus(info.getStatus() == null ? null : info.getStatus().getCode());
        }
    }

    /** 补齐 DTO 的脱敏/枚举字段。 */
    @AfterMapping
    default void fillDTO(Buyer buyer, @MappingTarget BuyerDTO dto) {
        BuyerInfo info = buyer.getBuyerInfo();
        if (info != null) {
            dto.setPhone(MaskUtil.maskPhone(info.getPhone()));
            dto.setStatus(info.getStatus() == null ? null : info.getStatus().getCode());
        }
    }
}
