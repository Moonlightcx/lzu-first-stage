package com.xingyun.training.user.domain.aggregate.seller.entity;

import com.xingyun.training.user.common.enums.account.UserStatusEnum;
import lombok.Data;

/**
 * <p> @description 卖家信息实体：只放卖家域自己的字段，账号信息复用 AccountInfo。
 *
 * @author : 训练项目组
 * @date : 2026-11-29
 **/
@Data
public class SellerInfo {

    /** 卖家 id */
    private Long sellerId;
    /** 卖家姓名 */
    private String name;
    /** 手机号 */
    private String phone;
    /** 店铺名 */
    private String shopName;
    /** 启用/禁用 */
    private UserStatusEnum status;
}
