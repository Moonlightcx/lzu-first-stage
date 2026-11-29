package com.xingyun.training.user.common.exception;

/**
 * <p> @description 错误码。
 *
 * @author : 训练项目组
 * @date : 2026-11-28
 **/
public enum UserServiceErrorCode {

    SUCCESS(0, "成功"),
    PARAM_ERROR(400, "参数错误"),
    UNAUTHORIZED(401, "未登录或登录已过期"),
    FORBIDDEN(403, "无权限"),
    NOT_FOUND(404, "资源不存在"),
    CONFLICT(409, "资源冲突"),
    INTERNAL_ERROR(500, "系统异常"),

    ACCOUNT_EXISTS(1001, "账号已存在"),
    LOGIN_FAILED(1002, "账号或密码错误"),
    ACCOUNT_DISABLED(1003, "账号已禁用"),
    PHONE_EXISTS(1004, "手机号已存在"),
    PASSWORD_ERROR(1005, "原密码错误"),

    BUYER_NOT_FOUND(2001, "买家不存在"),
    SELLER_NOT_FOUND(3001, "卖家不存在");

    private final int code;
    private final String message;

    UserServiceErrorCode(int code, String message) {
        this.code = code;
        this.message = message;
    }

    public int getCode() {
        return code;
    }

    public String getMessage() {
        return message;
    }
}
