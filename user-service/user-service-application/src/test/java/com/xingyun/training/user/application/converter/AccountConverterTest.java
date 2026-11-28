package com.xingyun.training.user.application.converter;

import com.xingyun.training.user.client.response.AccountResponse;
import com.xingyun.training.user.common.model.UserStatus;
import com.xingyun.training.user.common.model.UserType;
import com.xingyun.training.user.domain.model.account.Account;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * <p> @description 单元测试：AccountConverterTest。
 *
 * @author : 训练项目组
 * @date : 2026-11-28
 **/
class AccountConverterTest {

    @Test
    void toResponseMasksPhone() {
        Account account = new Account();
        account.setId(1L);
        account.setAccount("buyer01");
        account.setName("张三");
        account.setPhone("13800000001");
        account.setStatus(UserStatus.ENABLED);
        account.setRole(UserType.BUYER);

        AccountResponse response = AccountConverter.toResponse(account);

        assertEquals(1L, response.getAccountId());
        assertEquals("buyer01", response.getAccount());
        assertEquals("138****0001", response.getPhone());
        assertEquals(1, response.getStatus());
        assertEquals("BUYER", response.getRole());
    }
}
