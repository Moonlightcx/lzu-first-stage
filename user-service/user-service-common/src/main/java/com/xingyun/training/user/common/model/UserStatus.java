package com.xingyun.training.user.common.model;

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
