package com.xingyun.training.user.application.converter;

import com.xingyun.training.user.client.domain.response.account.AccountResponse;
import com.xingyun.training.user.common.domain.dto.account.AccountDTO;
import com.xingyun.training.user.common.enums.account.UserStatusEnum;
import com.xingyun.training.user.common.enums.account.UserTypeEnum;
import com.xingyun.training.user.domain.aggregate.account.root.Account;
import com.xingyun.training.user.domain.aggregate.account.valueobject.Phone;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

/**
 * <p> @description 单元测试：AccountConverterTest，按 AAA（Arrange / Act / Assert）组织。
 *
 * @author : 训练项目组
 * @date : 2026-11-28
 **/
class AccountConverterTest {

    @Test
    void toResponseMasksPhone() {
        // Arrange
        Account account = buildAccount();

        // Act
        AccountResponse response = AccountConverter.INSTANCE.toResponse(account);

        // Assert
        assertEquals(1L, response.getAccountId());
        assertEquals("buyer01", response.getAccount());
        assertEquals("张三", response.getName());
        assertEquals("138****0001", response.getPhone());
        assertEquals(UserStatusEnum.ENABLED.getCode(), response.getStatus());
        assertEquals(UserTypeEnum.BUYER.name(), response.getRole());
    }

    @Test
    void toResponseReturnsNullWhenInputIsNull() {
        // Arrange
        Account account = null;

        // Act
        AccountResponse response = AccountConverter.INSTANCE.toResponse(account);

        // Assert
        assertNull(response);
    }

    @Test
    void toResponseHandlesNullAccountInfoAndOptionalFields() {
        // Arrange
        Account withNullInfo = new Account();
        withNullInfo.setId(2L);
        withNullInfo.setAccountInfo(null);

        Account withEmptyFields = new Account();
        withEmptyFields.setId(3L);

        // Act
        AccountResponse nullInfoResponse = AccountConverter.INSTANCE.toResponse(withNullInfo);
        AccountResponse emptyFieldsResponse = AccountConverter.INSTANCE.toResponse(withEmptyFields);

        // Assert
        assertEquals(2L, nullInfoResponse.getAccountId());
        assertNull(nullInfoResponse.getAccount());
        assertNull(nullInfoResponse.getPhone());
        assertNull(nullInfoResponse.getStatus());
        assertNull(nullInfoResponse.getRole());

        assertEquals(3L, emptyFieldsResponse.getAccountId());
        assertNull(emptyFieldsResponse.getPhone());
        assertNull(emptyFieldsResponse.getStatus());
        assertNull(emptyFieldsResponse.getRole());
    }

    @Test
    void toDTOMasksPhone() {
        // Arrange
        Account account = buildAccount();

        // Act
        AccountDTO dto = AccountConverter.INSTANCE.toDTO(account);

        // Assert
        assertEquals(1L, dto.getAccountId());
        assertEquals("buyer01", dto.getAccount());
        assertEquals("张三", dto.getName());
        assertEquals("138****0001", dto.getPhone());
        assertEquals(UserStatusEnum.ENABLED.getCode(), dto.getStatus());
        assertEquals(UserTypeEnum.BUYER.name(), dto.getRole());
    }

    @Test
    void toDTOReturnsNullWhenInputIsNull() {
        // Arrange
        Account account = null;

        // Act
        AccountDTO dto = AccountConverter.INSTANCE.toDTO(account);

        // Assert
        assertNull(dto);
    }

    @Test
    void toDTOHandlesNullAccountInfoAndOptionalFields() {
        // Arrange
        Account withNullInfo = new Account();
        withNullInfo.setId(2L);
        withNullInfo.setAccountInfo(null);

        Account withEmptyFields = new Account();
        withEmptyFields.setId(3L);

        // Act
        AccountDTO nullInfoDto = AccountConverter.INSTANCE.toDTO(withNullInfo);
        AccountDTO emptyFieldsDto = AccountConverter.INSTANCE.toDTO(withEmptyFields);

        // Assert
        assertEquals(2L, nullInfoDto.getAccountId());
        assertNull(nullInfoDto.getPhone());
        assertNull(nullInfoDto.getStatus());
        assertNull(nullInfoDto.getRole());

        assertEquals(3L, emptyFieldsDto.getAccountId());
        assertNull(emptyFieldsDto.getPhone());
        assertNull(emptyFieldsDto.getStatus());
        assertNull(emptyFieldsDto.getRole());
    }

    /**
     * 构造测试用的完整账号聚合根。
     */
    private Account buildAccount() {
        Account account = new Account();
        account.setId(1L);
        account.getAccountInfo().setAccount("buyer01");
        account.getAccountInfo().setName("张三");
        account.getAccountInfo().setPhone(Phone.of("13800000001"));
        account.getAccountInfo().setStatus(UserStatusEnum.ENABLED);
        account.getAccountInfo().setRole(UserTypeEnum.BUYER);
        return account;
    }
}
