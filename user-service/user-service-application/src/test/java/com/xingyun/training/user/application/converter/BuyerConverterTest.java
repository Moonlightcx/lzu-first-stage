package com.xingyun.training.user.application.converter;

import com.xingyun.training.user.client.response.BuyerResponse;
import com.xingyun.training.user.common.model.UserStatus;
import com.xingyun.training.user.domain.model.buyer.Buyer;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * <p> @description 单元测试：BuyerConverterTest。
 *
 * @author : 训练项目组
 * @date : 2026-11-28
 **/
class BuyerConverterTest {

    @Test
    void toResponseMasksPhone() {
        Buyer buyer = new Buyer();
        buyer.setId(1L);
        buyer.setAccountId(2L);
        buyer.setName("张三");
        buyer.setPhone("13800000001");
        buyer.setStatus(UserStatus.ENABLED);
        buyer.setCooperationStatus(1);

        BuyerResponse response = BuyerConverter.toResponse(buyer);

        assertEquals(1L, response.getBuyerId());
        assertEquals(2L, response.getAccountId());
        assertEquals("138****0001", response.getPhone());
        assertEquals(1, response.getStatus());
        assertEquals(1, response.getCooperationStatus());
    }
}
