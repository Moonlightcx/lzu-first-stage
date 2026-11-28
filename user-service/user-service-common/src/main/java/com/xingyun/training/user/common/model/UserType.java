package com.xingyun.training.user.common.model;

/**
 * <p> @description 用户角色枚举。
 *
 * @author : 训练项目组
 * @date : 2026-11-28
 **/
public enum UserType {
    BUYER,
    SELLER;

    public static UserType from(String value) {
        if (value == null) {
            throw new IllegalArgumentException("role is null");
        }
        return UserType.valueOf(value.trim().toUpperCase());
    }
}
