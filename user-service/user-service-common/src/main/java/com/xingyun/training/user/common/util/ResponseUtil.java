package com.xingyun.training.user.common.util;

import com.xingyun.training.user.common.domain.response.ApiResponse;
import com.xingyun.training.user.common.exception.UserServiceErrorCode;

/**
 * <p> @description 统一响应静态工具类：避免 ApiResponse 变成充血模型。
 *
 * @author : 训练项目组
 * @date : 2026-12-01
 **/
public final class ResponseUtil {

    /** 成功码 */
    public static final int SUCCESS_CODE = 0;
    /** 成功提示 */
    public static final String SUCCESS_MESSAGE = "success";

    private ResponseUtil() {
    }

    /**
     * 成功响应（带数据）。
     */
    public static <T> ApiResponse<T> success(T data) {
        return new ApiResponse<>(SUCCESS_CODE, SUCCESS_MESSAGE, data);
    }

    /**
     * 成功响应（无数据）。
     */
    public static <T> ApiResponse<T> success() {
        return new ApiResponse<>(SUCCESS_CODE, SUCCESS_MESSAGE, null);
    }

    /**
     * 按错误码返回失败响应。
     */
    public static <T> ApiResponse<T> error(UserServiceErrorCode errorCode) {
        return new ApiResponse<>(errorCode.getCode(), errorCode.getMessage(), null);
    }

    /**
     * 自定义错误码返回失败响应。
     */
    public static <T> ApiResponse<T> error(int code, String message) {
        return new ApiResponse<>(code, message, null);
    }
}
