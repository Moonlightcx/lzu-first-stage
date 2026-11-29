package com.xingyun.training.user.infrastructure.db.converter;

import com.xingyun.training.user.common.enums.account.UserStatusEnum;
import com.xingyun.training.user.domain.aggregate.buyer.root.Buyer;
import com.xingyun.training.user.infrastructure.db.entity.BuyerPO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

/**
 * <p> @description 买家 Domain <-> PO 转换器（MapStruct）。
 *
 * @author : 训练项目组
 * @date : 2026-11-29
 **/
@Mapper(componentModel = "spring")
public interface BuyerPOConverter {

    /** 转换为 PO。 */
    @Mapping(target = "accountId", source = "accountInfo.accountId")
    @Mapping(target = "name", source = "buyerInfo.name")
    @Mapping(target = "phone", source = "buyerInfo.phone")
    @Mapping(target = "status", source = "buyerInfo.status")
    @Mapping(target = "cooperationStatus", source = "buyerInfo.cooperationStatus")
    BuyerPO toPO(Buyer buyer);

    /** 转换为领域对象。 */
    @Mapping(target = "buyerInfo.buyerId", source = "id")
    @Mapping(target = "buyerInfo.name", source = "name")
    @Mapping(target = "buyerInfo.phone", source = "phone")
    @Mapping(target = "buyerInfo.status", source = "status")
    @Mapping(target = "buyerInfo.cooperationStatus", source = "cooperationStatus")
    @Mapping(target = "accountInfo.accountId", source = "accountId")
    Buyer toDomain(BuyerPO po);
    /** toStatus。 */

    default UserStatusEnum toStatus(Integer code) {
        return UserStatusEnum.from(code);
    }
    /** fromStatus。 */

    default Integer fromStatus(UserStatusEnum status) {
        return status == null ? null : status.getCode();
    }
}
