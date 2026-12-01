package com.xingyun.training.user.common.enums.account;

import com.xingyun.training.user.common.exception.BizException;
import com.xingyun.training.user.common.exception.UserServiceErrorCode;

/**
 * <p> @description 用户角色枚举。
 *
 * @author : 训练项目组
 * @date : 2026-11-28
 **/
public enum UserTypeEnum {
    BUYER,
    SELLER;

    /**
     * 从字符串解析角色；非法值统一抛业务异常。
     */
    public static UserTypeEnum from(String value) {
        if (value == null || value.isBlank()) {
            throw new BizException(UserServiceErrorCode.ROLE_INVALID);
        }
        try {
            return UserTypeEnum.valueOf(value.trim().toUpperCase());
        } catch (IllegalArgumentException e) {
            throw new BizException(UserServiceErrorCode.ROLE_INVALID);
        }
    }
}
