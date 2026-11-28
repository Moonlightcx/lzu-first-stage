package com.xingyun.training.user.domain.service;

import com.xingyun.training.user.common.model.UserStatus;
import com.xingyun.training.user.domain.model.buyer.Buyer;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * <p> @description 单元测试：BuyerDomainServiceTest。
 *
 * @author : 训练项目组
 * @date : 2026-11-28
 **/
class BuyerDomainServiceTest {

    @Test
    void createBuyerWithDefaults() {
        Buyer buyer = BuyerDomainService.create(10L, "张三", "13800000001");
        assertEquals(10L, buyer.getAccountId());
        assertEquals("张三", buyer.getName());
        assertEquals("13800000001", buyer.getPhone());
        assertEquals(UserStatus.ENABLED, buyer.getStatus());
        assertEquals(1, buyer.getCooperationStatus());
    }
}
