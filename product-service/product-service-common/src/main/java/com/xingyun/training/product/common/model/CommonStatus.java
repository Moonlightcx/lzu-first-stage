package com.xingyun.training.product.common.model;

public enum CommonStatus {
    ENABLED(1),
    DISABLED(0);

    private final int code;
    CommonStatus(int code) { this.code = code; }
    public int getCode() { return code; }
    public static CommonStatus from(Integer code) { return code != null && code == 1 ? ENABLED : DISABLED; }
}
