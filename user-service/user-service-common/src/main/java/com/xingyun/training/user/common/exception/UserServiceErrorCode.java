package com.xingyun.training.user.common.exception;

/**
 * <p> @description 错误码枚举：所有业务异常必须使用这里的枚举，禁止在业务代码里散落错误文案。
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
    ACCOUNT_EMPTY(1006, "账号不能为空"),
    ROLE_INVALID(1007, "角色值非法"),
    STATUS_INVALID(1008, "状态值非法"),
    COOPERATION_STATUS_INVALID(1009, "合作状态值非法"),
    ONLY_OPERATE_SELF_ACCOUNT(1010, "只能操作自己的账号"),
    ONLY_MODIFY_SELF_PASSWORD(1011, "只能修改自己的密码"),
    DUPLICATE_ACCOUNT_OR_PHONE(1012, "账号或手机号已存在"),
    ACCOUNT_NOT_FOUND(1013, "账号不存在"),

    BUYER_NOT_FOUND(2001, "买家不存在"),
    BUYER_DISABLED(2002, "买家已禁用"),

    SELLER_NOT_FOUND(3001, "卖家不存在"),
    SELLER_DISABLED(3002, "卖家已禁用"),

    TOKEN_ABILITY_NOT_FOUND(6001, "Token 能力实现不存在"),
    PASSWORD_ABILITY_NOT_FOUND(6002, "密码能力实现不存在"),

    TODO_NOT_IMPLEMENTED(5001, "第一周作业未实现");

    /** 业务码 */
    private final int code;
    /** 错误文案 */
    private final String message;

    UserServiceErrorCode(int code, String message) {
        this.code = code;
        this.message = message;
    }

    /**
     * 获取业务错误码。
     */
    public int getCode() {
        return code;
    }

    /**
     * 获取错误提示文案。
     */
    public String getMessage() {
        return message;
    }
}
