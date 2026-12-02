package com.xingyun.training.user.infrastructure.db.converter;

import com.xingyun.training.user.common.enums.account.UserStatusEnum;
import com.xingyun.training.user.domain.aggregate.seller.root.Seller;
import com.xingyun.training.user.infrastructure.db.entity.SellerPO;
import org.mapstruct.Builder;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

/**
 * <p> @description 卖家 Domain <-> PO 转换器（MapStruct）。
 *
 * @author : 训练项目组
 * @date : 2026-11-29
 **/
@Mapper(builder = @Builder(disableBuilder = true))
public interface SellerPOConverter {

    /** 静态转换器实例，直接通过 INSTANCE 使用，不交给 Spring 注入。 */
    SellerPOConverter INSTANCE = Mappers.getMapper(SellerPOConverter.class);


    /** 转换为 PO。 */
    @Mapping(target = "accountId", source = "accountInfo.accountId")
    @Mapping(target = "name", source = "sellerInfo.name")
    @Mapping(target = "phone", source = "sellerInfo.phone")
    @Mapping(target = "shopName", source = "sellerInfo.shopName")
    @Mapping(target = "status", source = "sellerInfo.status")
    SellerPO toPO(Seller seller);

    /** 转换为领域对象。 */
    @Mapping(target = "sellerInfo.sellerId", source = "id")
    @Mapping(target = "sellerInfo.name", source = "name")
    @Mapping(target = "sellerInfo.phone", source = "phone")
    @Mapping(target = "sellerInfo.shopName", source = "shopName")
    @Mapping(target = "sellerInfo.status", source = "status")
    @Mapping(target = "accountInfo.accountId", source = "accountId")
    Seller toDomain(SellerPO po);

    /** 将状态码转换为用户状态枚举。 */
    default UserStatusEnum toStatus(Integer code) {
        return UserStatusEnum.from(code);
    }

    /** 将用户状态枚举转换为状态码。 */
    default Integer fromStatus(UserStatusEnum status) {
        return status == null ? null : status.getCode();
    }
}
