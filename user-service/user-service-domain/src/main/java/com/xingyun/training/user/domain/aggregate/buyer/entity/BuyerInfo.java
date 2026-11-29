package com.xingyun.training.user.domain.aggregate.buyer.entity;

import com.xingyun.training.user.common.enums.account.UserStatusEnum;
import lombok.Data;

/**
 * <p> @description 买家信息实体：只放买家域自己的字段，账号信息复用 AccountInfo。
 *
 * @author : 训练项目组
 * @date : 2026-11-29
 **/
@Data
public class BuyerInfo {

    /** 买家 id */
    private Long buyerId;
    /** 买家姓名 */
    private String name;
    /** 手机号 */
    private String phone;
    /** 启用/禁用 */
    private UserStatusEnum status;
    /** 1 合作中，2 终止合作 */
    private Integer cooperationStatus;
}
