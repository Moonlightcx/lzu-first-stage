package com.xingyun.training.user.infrastructure.db.converter;

import com.xingyun.training.user.common.enums.account.UserStatusEnum;
import com.xingyun.training.user.common.enums.account.UserTypeEnum;
import com.xingyun.training.user.domain.aggregate.account.root.Account;
import com.xingyun.training.user.domain.aggregate.account.valueobject.Password;
import com.xingyun.training.user.domain.aggregate.account.valueobject.Phone;
import com.xingyun.training.user.infrastructure.db.entity.AccountPO;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;

/**
 * <p> @description 单元测试：AccountPOConverterTest，按 AAA（Arrange / Act / Assert）组织。
 *
 * @author : 训练项目组
 * @date : 2026-12-02
 **/
class AccountPOConverterTest {

    private static final long ACCOUNT_ID = 1001L;
    private static final long CREATED_AT = 1700000000000L;
    private static final long UPDATED_AT = 1700000001000L;
    private static final int VERSION = 1;

    @Test
    void shouldReturnNullWhenInputIsNull() {
        // Arrange
        AccountPO nullPo = null;
        Account nullDomain = null;

        // Act
        Account domainResult = AccountPOConverter.INSTANCE.toDomain(nullPo);
        AccountPO poResult = AccountPOConverter.INSTANCE.toPO(nullDomain);

        // Assert
        assertNull(domainResult);
        assertNull(poResult);
    }

    @Test
    void shouldConvertPOToDomainWithAllFields() {
        // Arrange
        AccountPO po = new AccountPO();
        po.setId(ACCOUNT_ID);
        po.setAccount("buyer01");
        po.setPasswordHash("bcrypt-hash");
        po.setName("张三");
        po.setPhone("13800000001");
        po.setStatus(UserStatusEnum.ENABLED.getCode());
        po.setRole(UserTypeEnum.BUYER.name());
        po.setCreatedAt(CREATED_AT);
        po.setUpdatedAt(UPDATED_AT);
        po.setVersion(VERSION);

        // Act
        Account domain = AccountPOConverter.INSTANCE.toDomain(po);

        // Assert
        assertNotNull(domain);
        assertEquals(ACCOUNT_ID, domain.getId());
        assertEquals(ACCOUNT_ID, domain.getAccountInfo().getAccountId());
        assertEquals("buyer01", domain.getAccountInfo().getAccount());
        assertEquals("bcrypt-hash", domain.getAccountInfo().getPassword().getHash());
        assertEquals("张三", domain.getAccountInfo().getName());
        assertEquals("13800000001", domain.getAccountInfo().getPhone().getValue());
        assertEquals(UserStatusEnum.ENABLED, domain.getAccountInfo().getStatus());
        assertEquals(UserTypeEnum.BUYER, domain.getAccountInfo().getRole());
        assertEquals(CREATED_AT, domain.getCreatedAt());
        assertEquals(UPDATED_AT, domain.getUpdatedAt());
        assertEquals(VERSION, domain.getVersion());
    }

    @Test
    void shouldHandleNullNestedFieldsWhenConvertingPOToDomain() {
        // Arrange
        AccountPO po = new AccountPO();
        po.setId(ACCOUNT_ID);
        po.setAccount("buyer02");

        // Act
        Account domain = AccountPOConverter.INSTANCE.toDomain(po);

        // Assert
        assertNotNull(domain);
        assertEquals(ACCOUNT_ID, domain.getId());
        assertEquals("buyer02", domain.getAccountInfo().getAccount());
        assertNull(domain.getAccountInfo().getPassword());
        assertNull(domain.getAccountInfo().getPhone());
        assertNull(domain.getAccountInfo().getStatus());
        assertNull(domain.getAccountInfo().getRole());
    }

    @Test
    void shouldConvertDomainToPOWithAllFields() {
        // Arrange
        Account account = new Account();
        account.setId(ACCOUNT_ID);
        account.setCreatedAt(CREATED_AT);
        account.setUpdatedAt(UPDATED_AT);
        account.setVersion(VERSION);
        account.getAccountInfo().setAccountId(ACCOUNT_ID);
        account.getAccountInfo().setAccount("seller01");
        account.getAccountInfo().setPassword(Password.of("bcrypt-hash"));
        account.getAccountInfo().setName("李四");
        account.getAccountInfo().setPhone(Phone.of("13900000002"));
        account.getAccountInfo().setStatus(UserStatusEnum.DISABLED);
        account.getAccountInfo().setRole(UserTypeEnum.SELLER);

        // Act
        AccountPO po = AccountPOConverter.INSTANCE.toPO(account);

        // Assert
        assertNotNull(po);
        assertEquals(ACCOUNT_ID, po.getId());
        assertEquals("seller01", po.getAccount());
        assertEquals("bcrypt-hash", po.getPasswordHash());
        assertEquals("李四", po.getName());
        assertEquals("13900000002", po.getPhone());
        assertEquals(UserStatusEnum.DISABLED.getCode(), po.getStatus());
        assertEquals(UserTypeEnum.SELLER.name(), po.getRole());
        assertEquals(CREATED_AT, po.getCreatedAt());
        assertEquals(UPDATED_AT, po.getUpdatedAt());
        assertEquals(VERSION, po.getVersion());
    }

    @Test
    void shouldHandleNullNestedValueObjectsWhenConvertingDomainToPO() {
        // Arrange
        Account account = new Account();
        account.setId(ACCOUNT_ID);
        account.getAccountInfo().setAccount("seller02");

        // Act
        AccountPO po = AccountPOConverter.INSTANCE.toPO(account);

        // Assert
        assertNotNull(po);
        assertEquals(ACCOUNT_ID, po.getId());
        assertEquals("seller02", po.getAccount());
        assertNull(po.getPasswordHash());
        assertNull(po.getPhone());
        assertNull(po.getStatus());
        assertNull(po.getRole());
    }
}
