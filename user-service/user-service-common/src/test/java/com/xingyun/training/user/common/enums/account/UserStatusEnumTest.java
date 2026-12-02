package com.xingyun.training.user.common.enums.account;

import com.xingyun.training.user.common.exception.BizException;
import com.xingyun.training.user.common.exception.UserServiceErrorCode;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

/**
 * <p> @description 单元测试：UserStatusEnumTest，按 AAA（Arrange / Act / Assert）组织。
 *
 * @author : 训练项目组
 * @date : 2026-12-02
 **/
class UserStatusEnumTest {

    private static final int INVALID_STATUS_CODE = 99;

    @Test
    void shouldReturnEnabledWhenCodeIsOne() {
        // Arrange
        Integer code = UserStatusEnum.ENABLED.getCode();

        // Act
        UserStatusEnum status = UserStatusEnum.from(code);

        // Assert
        assertEquals(UserStatusEnum.ENABLED, status);
    }

    @Test
    void shouldReturnDisabledWhenCodeIsZero() {
        // Arrange
        Integer code = UserStatusEnum.DISABLED.getCode();

        // Act
        UserStatusEnum status = UserStatusEnum.from(code);

        // Assert
        assertEquals(UserStatusEnum.DISABLED, status);
    }

    @Test
    void shouldReturnNullWhenCodeIsNull() {
        // Arrange
        Integer code = null;

        // Act
        UserStatusEnum status = UserStatusEnum.from(code);

        // Assert
        assertNull(status);
    }

    @Test
    void shouldThrowStatusInvalidWhenCodeIsUnknown() {
        // Arrange
        Integer code = INVALID_STATUS_CODE;

        // Act
        BizException ex = assertThrows(BizException.class, () -> UserStatusEnum.from(code));

        // Assert
        assertEquals(UserServiceErrorCode.STATUS_INVALID.getCode(), ex.getCode());
    }
}
