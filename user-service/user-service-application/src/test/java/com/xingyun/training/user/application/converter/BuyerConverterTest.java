package com.xingyun.training.user.application.converter;

import com.xingyun.training.user.client.domain.response.buyer.BuyerResponse;
import com.xingyun.training.user.common.domain.dto.buyer.BuyerDTO;
import com.xingyun.training.user.common.enums.account.UserStatusEnum;
import com.xingyun.training.user.common.enums.buyer.CooperationStatusEnum;
import com.xingyun.training.user.domain.aggregate.buyer.root.Buyer;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

/**
 * <p> @description 单元测试：BuyerConverterTest，按 AAA（Arrange / Act / Assert）组织。
 *
 * @author : 训练项目组
 * @date : 2026-11-28
 **/
class BuyerConverterTest {

    @Test
    void toResponseMasksPhone() {
        // Arrange
        Buyer buyer = buildBuyer();

        // Act
        BuyerResponse response = BuyerConverter.INSTANCE.toResponse(buyer);

        // Assert
        assertEquals(1L, response.getBuyerId());
        assertEquals(2L, response.getAccountId());
        assertEquals("张三", response.getName());
        assertEquals("138****0001", response.getPhone());
        assertEquals(UserStatusEnum.ENABLED.getCode(), response.getStatus());
        assertEquals(CooperationStatusEnum.IN_PROGRESS.getCode(), response.getCooperationStatus());
    }

    @Test
    void toResponseReturnsNullWhenInputIsNull() {
        // Arrange
        Buyer buyer = null;

        // Act
        BuyerResponse response = BuyerConverter.INSTANCE.toResponse(buyer);

        // Assert
        assertNull(response);
    }

    @Test
    void toResponseHandlesNullBuyerInfoAndOptionalFields() {
        // Arrange
        Buyer withNullInfo = new Buyer();
        withNullInfo.setId(3L);
        withNullInfo.setAccountInfo(null);
        withNullInfo.setBuyerInfo(null);

        Buyer withEmptyFields = new Buyer();
        withEmptyFields.setId(4L);

        // Act
        BuyerResponse nullInfoResponse = BuyerConverter.INSTANCE.toResponse(withNullInfo);
        BuyerResponse emptyFieldsResponse = BuyerConverter.INSTANCE.toResponse(withEmptyFields);

        // Assert
        assertEquals(3L, nullInfoResponse.getBuyerId());
        assertNull(nullInfoResponse.getAccountId());
        assertNull(nullInfoResponse.getName());
        assertNull(nullInfoResponse.getPhone());
        assertNull(nullInfoResponse.getStatus());
        assertNull(nullInfoResponse.getCooperationStatus());

        assertEquals(4L, emptyFieldsResponse.getBuyerId());
        assertNull(emptyFieldsResponse.getPhone());
        assertNull(emptyFieldsResponse.getStatus());
    }

    @Test
    void toDTOMasksPhone() {
        // Arrange
        Buyer buyer = buildBuyer();

        // Act
        BuyerDTO dto = BuyerConverter.INSTANCE.toDTO(buyer);

        // Assert
        assertEquals(1L, dto.getBuyerId());
        assertEquals(2L, dto.getAccountId());
        assertEquals("张三", dto.getName());
        assertEquals("138****0001", dto.getPhone());
        assertEquals(UserStatusEnum.ENABLED.getCode(), dto.getStatus());
        assertEquals(CooperationStatusEnum.IN_PROGRESS.getCode(), dto.getCooperationStatus());
    }

    @Test
    void toDTOReturnsNullWhenInputIsNull() {
        // Arrange
        Buyer buyer = null;

        // Act
        BuyerDTO dto = BuyerConverter.INSTANCE.toDTO(buyer);

        // Assert
        assertNull(dto);
    }

    @Test
    void toDTOHandlesNullBuyerInfoAndOptionalFields() {
        // Arrange
        Buyer withNullInfo = new Buyer();
        withNullInfo.setId(3L);
        withNullInfo.setAccountInfo(null);
        withNullInfo.setBuyerInfo(null);

        Buyer withEmptyFields = new Buyer();
        withEmptyFields.setId(4L);

        // Act
        BuyerDTO nullInfoDto = BuyerConverter.INSTANCE.toDTO(withNullInfo);
        BuyerDTO emptyFieldsDto = BuyerConverter.INSTANCE.toDTO(withEmptyFields);

        // Assert
        assertEquals(3L, nullInfoDto.getBuyerId());
        assertNull(nullInfoDto.getAccountId());
        assertNull(nullInfoDto.getPhone());
        assertNull(nullInfoDto.getStatus());

        assertEquals(4L, emptyFieldsDto.getBuyerId());
        assertNull(emptyFieldsDto.getPhone());
        assertNull(emptyFieldsDto.getStatus());
    }

    /**
     * 构造测试用的完整买家聚合根。
     */
    private Buyer buildBuyer() {
        Buyer buyer = new Buyer();
        buyer.setId(1L);
        buyer.getAccountInfo().setAccountId(2L);
        buyer.getBuyerInfo().setName("张三");
        buyer.getBuyerInfo().setPhone("13800000001");
        buyer.getBuyerInfo().setStatus(UserStatusEnum.ENABLED);
        buyer.getBuyerInfo().setCooperationStatus(CooperationStatusEnum.IN_PROGRESS.getCode());
        return buyer;
    }
}
