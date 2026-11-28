package com.xingyun.training.user.domain.model.account;

import com.xingyun.training.user.common.api.ErrorCode;
import com.xingyun.training.user.common.exception.BizException;
import com.xingyun.training.user.common.model.UserStatus;
import com.xingyun.training.user.common.model.UserType;
import com.xingyun.training.user.domain.model.BaseEntity;
import com.xingyun.training.user.domain.service.PasswordHasher;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
public class Account extends BaseEntity {

    private String account;
    private Password password;
    private String name;
    private String phone;
    private UserStatus status;
    private UserType role;

    public void verifyPassword(String raw, PasswordHasher hasher) {
        if (password == null || !password.matches(raw, hasher)) {
            throw new BizException(ErrorCode.LOGIN_FAILED);
        }
    }

    public void assertEnabled() {
        if (status == UserStatus.DISABLED) {
            throw new BizException(ErrorCode.ACCOUNT_DISABLED);
        }
    }

    public void changePassword(String raw, PasswordHasher hasher) {
        this.password = Password.of(hasher.encode(raw));
    }
}
