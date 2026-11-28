package com.xingyun.training.user.domain.model.account;

import com.xingyun.training.user.common.api.ErrorCode;
import com.xingyun.training.user.common.exception.BizException;
import com.xingyun.training.user.common.model.UserStatus;
import com.xingyun.training.user.common.model.UserType;
import com.xingyun.training.user.domain.model.BaseEntity;
import com.xingyun.training.user.domain.service.PasswordHasher;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * <p> @description 账号聚合根：承载账号、密码、角色、状态。
 *
 * @author : 训练项目组
 * @date : 2026-11-28
 **/
@Data
@EqualsAndHashCode(callSuper = true)
public class Account extends BaseEntity {

    /** 登录账号，全局唯一 */
    private String account;
    /** 密码值对象，只保存 BCrypt hash */
    private Password password;
    /** 账号名称 */
    private String name;
    /** 手机号，全局唯一 */
    private String phone;
    /** 启用/禁用 */
    private UserStatus status;
    /** BUYER / SELLER */
    private UserType role;

    /**
     * 校验明文密码；不匹配时抛 LOGIN_FAILED。
     */
    public void verifyPassword(String raw, PasswordHasher hasher) {
        if (password == null || !password.matches(raw, hasher)) {
            throw new BizException(ErrorCode.LOGIN_FAILED);
        }
    }

    /**
     * 禁用账号不允许继续登录。
     */
    public void assertEnabled() {
        if (status == UserStatus.DISABLED) {
            throw new BizException(ErrorCode.ACCOUNT_DISABLED);
        }
    }

    /**
     * 修改密码：只保存 hash，不保存明文。
     */
    public void changePassword(String raw, PasswordHasher hasher) {
        this.password = Password.of(hasher.encode(raw));
    }
}
