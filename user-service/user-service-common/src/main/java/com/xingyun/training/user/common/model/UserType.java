package com.xingyun.training.user.common.model;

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
