package com.xingyun.training.user.common.exception;

/**
 * <p> @description 业务异常：只允许通过 ErrorCode 枚举抛出，避免散落字符串错误信息。
 *
 * @author : 训练项目组
 * @date : 2026-11-28
 **/
public class BizException extends RuntimeException {

    /** 错误码 */
    private final int code;

    /**
     * 使用错误码枚举构造业务异常。
     */
    public BizException(UserServiceErrorCode errorCode) {
        super(errorCode.getMessage());
        this.code = errorCode.getCode();
    }

    /**
     * 获取业务错误码。
     */
    public int getCode() {
        return code;
    }
}
