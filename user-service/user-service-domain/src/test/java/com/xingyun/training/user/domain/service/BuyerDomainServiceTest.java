package com.xingyun.training.user.domain.service;

import com.xingyun.training.user.common.enums.account.UserStatusEnum;
import com.xingyun.training.user.common.enums.buyer.CooperationStatusEnum;
import com.xingyun.training.user.domain.aggregate.account.root.Account;
import com.xingyun.training.user.domain.aggregate.buyer.root.Buyer;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * <p> @description 单元测试：BuyerDomainServiceTest，按 given/when/then 组织。
 *
 * @author : 训练项目组
 * @date : 2026-11-28
 **/
class BuyerDomainServiceTest {

    @Test
    void createBuyerWithDefaults() {
        // given
        Account account = new Account();
        account.setId(10L);
        account.getAccountInfo().setAccountId(10L);

        // when
        Buyer buyer = BuyerDomainService.create(account, "张三", "13800000001");

        // then
        assertEquals(10L, buyer.getAccountInfo().getAccountId());
        assertEquals("张三", buyer.getBuyerInfo().getName());
        assertEquals("13800000001", buyer.getBuyerInfo().getPhone());
        assertEquals(UserStatusEnum.ENABLED, buyer.getBuyerInfo().getStatus());
        assertEquals(CooperationStatusEnum.IN_PROGRESS.getCode(),
                buyer.getBuyerInfo().getCooperationStatus());
    }
}
