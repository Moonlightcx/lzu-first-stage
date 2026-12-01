package com.xingyun.training.user.application.converter;

import com.xingyun.training.user.client.domain.response.account.AccountResponse;
import com.xingyun.training.user.common.enums.account.UserStatusEnum;
import com.xingyun.training.user.common.enums.account.UserTypeEnum;
import com.xingyun.training.user.domain.aggregate.account.root.Account;
import com.xingyun.training.user.domain.aggregate.account.valueobject.Phone;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * <p> @description 单元测试：AccountConverterTest，按 given/when/then 组织。
 *
 * @author : 训练项目组
 * @date : 2026-11-28
 **/
class AccountConverterTest {

    @Test
    void toResponseMasksPhone() {
        // Arrange: setup
        Account account = new Account();
        account.setId(1L);
        account.getAccountInfo().setAccount("buyer01");
        account.getAccountInfo().setName("张三");
        account.getAccountInfo().setPhone(Phone.of("13800000001"));
        account.getAccountInfo().setStatus(UserStatusEnum.ENABLED);
        account.getAccountInfo().setRole(UserTypeEnum.BUYER);

        // Act: run
        AccountResponse response = AccountConverter.INSTANCE.toResponse(account);

        // Assert: verify（结果断言 + 交互验证）
        assertEquals(1L, response.getAccountId());
        assertEquals("buyer01", response.getAccount());
        assertEquals("138****0001", response.getPhone());
        assertEquals(UserStatusEnum.ENABLED.getCode(), response.getStatus());
        assertEquals(UserTypeEnum.BUYER.name(), response.getRole());
    }
}
