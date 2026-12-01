package com.xingyun.training.user.application.converter;

import com.xingyun.training.user.client.domain.response.buyer.BuyerResponse;
import com.xingyun.training.user.common.enums.account.UserStatusEnum;
import com.xingyun.training.user.common.enums.buyer.CooperationStatusEnum;
import com.xingyun.training.user.domain.aggregate.buyer.root.Buyer;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * <p> @description 单元测试：BuyerConverterTest，按 given/when/then 组织。
 *
 * @author : 训练项目组
 * @date : 2026-11-28
 **/
class BuyerConverterTest {

    @Test
    void toResponseMasksPhone() {
        // Arrange: setup
        Buyer buyer = new Buyer();
        buyer.setId(1L);
        buyer.getAccountInfo().setAccountId(2L);
        buyer.getBuyerInfo().setName("张三");
        buyer.getBuyerInfo().setPhone("13800000001");
        buyer.getBuyerInfo().setStatus(UserStatusEnum.ENABLED);
        buyer.getBuyerInfo().setCooperationStatus(CooperationStatusEnum.IN_PROGRESS.getCode());

        // Act: run
        BuyerResponse response = BuyerConverter.INSTANCE.toResponse(buyer);

        // Assert: verify（结果断言 + 交互验证）
        assertEquals(1L, response.getBuyerId());
        assertEquals(2L, response.getAccountId());
        assertEquals("138****0001", response.getPhone());
        assertEquals(UserStatusEnum.ENABLED.getCode(), response.getStatus());
        assertEquals(CooperationStatusEnum.IN_PROGRESS.getCode(), response.getCooperationStatus());
    }
}
