package com.xingyun.training.user.domain.aggregate.account.entity;

import com.xingyun.training.user.common.enums.account.UserStatusEnum;
import com.xingyun.training.user.common.enums.account.UserTypeEnum;
import com.xingyun.training.user.domain.aggregate.account.valueobject.Password;
import com.xingyun.training.user.domain.aggregate.account.valueobject.Phone;
import lombok.Data;

/**
 * <p> @description 账号信息实体：被 Account/Buyer/Seller 聚合复用。
 *
 * @author : 训练项目组
 * @date : 2026-11-29
 **/
@Data
public class AccountInfo {

    /** 账号 id */
    private Long accountId;
    /** 登录账号，全局唯一 */
    private String account;
    /** 密码值对象，只保存 BCrypt hash */
    private Password password;
    /** 账号名称 */
    private String name;
    /** 手机号值对象 */
    private Phone phone;
    /** 启用/禁用 */
    private UserStatusEnum status;
    /** BUYER / SELLER */
    private UserTypeEnum role;
}
