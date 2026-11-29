package com.xingyun.training.user.infrastructure.db.converter;

import com.xingyun.training.user.common.enums.account.UserStatusEnum;
import com.xingyun.training.user.domain.aggregate.seller.root.Seller;
import com.xingyun.training.user.infrastructure.db.entity.SellerPO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

/**
 * <p> @description 卖家 Domain <-> PO 转换器（MapStruct）。
 *
 * @author : 训练项目组
 * @date : 2026-11-29
 **/
@Mapper(componentModel = "spring")
public interface SellerPOConverter {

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
    /** toStatus。 */

    default UserStatusEnum toStatus(Integer code) {
        return UserStatusEnum.from(code);
    }
    /** fromStatus。 */

    default Integer fromStatus(UserStatusEnum status) {
        return status == null ? null : status.getCode();
    }
}
