package com.xingyun.training.user.common.model;

/**
 * <p> @description 用户状态枚举。
 *
 * @author : 训练项目组
 * @date : 2026-11-28
 **/
public enum UserStatus {
    ENABLED(1),
    DISABLED(0);

    private final int code;

    UserStatus(int code) {
        this.code = code;
    }

    public int getCode() {
        return code;
    }

    public static UserStatus from(Integer code) {
        if (code == null) {
            return null;
        }
        return code == 1 ? ENABLED : DISABLED;
    }
}
