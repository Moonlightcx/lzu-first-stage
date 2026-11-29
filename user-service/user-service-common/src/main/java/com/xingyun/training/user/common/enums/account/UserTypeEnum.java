package com.xingyun.training.user.common.enums.account;

/**
 * <p> @description 用户角色枚举。
 *
 * @author : 训练项目组
 * @date : 2026-11-28
 **/
public enum UserTypeEnum {
    BUYER,
    SELLER;

    public static UserTypeEnum from(String value) {
        if (value == null) {
            throw new IllegalArgumentException("role is null");
        }
        return UserTypeEnum.valueOf(value.trim().toUpperCase());
    }
}
