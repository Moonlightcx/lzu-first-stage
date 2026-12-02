package com.xingyun.training.user.common.enums.account;

import com.xingyun.training.user.common.exception.BizException;
import com.xingyun.training.user.common.exception.UserServiceErrorCode;

/**
 * <p> @description 用户状态枚举。
 *
 * @author : 训练项目组
 * @date : 2026-11-28
 **/
public enum UserStatusEnum {
    ENABLED(1),
    DISABLED(0);

    /** 状态码 */
    private final int code;

    UserStatusEnum(int code) {
        this.code = code;
    }

    /**
     * 获取状态码。
     */
    public int getCode() {
        return code;
    }

    /**
     * 从状态码解析；未知状态统一抛业务异常。
     */
    public static UserStatusEnum from(Integer code) {
        if (code == null) {
            return null;
        }
        for (UserStatusEnum status : values()) {
            if (status.code == code) {
                return status;
            }
        }
        throw new BizException(UserServiceErrorCode.STATUS_INVALID);
    }
}
