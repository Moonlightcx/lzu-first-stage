package com.xingyun.training.pay.infrastructure.port.ability.user;

import com.xingyun.training.pay.common.exception.BizException;
import com.xingyun.training.pay.domain.aggregate.order.valueobject.BuyerInfo;
import com.xingyun.training.pay.infrastructure.port.rpc.user.UserProxy;
import com.xingyun.training.user.client.domain.response.buyer.BuyerResponse;
import com.xingyun.training.user.common.domain.response.ApiResponse;
import feign.FeignException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

/**
 * <p> @description 用户能力实现单元测试（Mockito，不启动 Spring）。
 *
 * @author : 训练项目组
 * @date : 2026-11-28
 **/
class UserAbilityImplTest {

    private final UserProxy userProxy = mock(UserProxy.class);
    private final UserAbilityImpl userAbility = new UserAbilityImpl(userProxy);

    private static FeignException feignException(int status) {
        FeignException e = mock(FeignException.class);
        when(e.status()).thenReturn(status);
        return e;
    }

    @Test
    void getBuyer_shouldMapBuyerInfo() {
        BuyerResponse dto = new BuyerResponse();
        dto.setBuyerId(100L);
        dto.setAccountId(200L);
        dto.setName("张三");
        dto.setStatus(1);
        when(userProxy.detail(100L)).thenReturn(new ApiResponse<>(0, "成功", dto));

        BuyerInfo info = userAbility.getBuyer(100L);

        assertEquals(100L, info.getBuyerId());
        assertEquals(200L, info.getAccountId());
        assertEquals("张三", info.getName());
        assertEquals(1, info.getStatus());
        verify(userProxy).detail(100L);
    }

    @Test
    void getBuyer_shouldTranslate404ToNotFound() {
        when(userProxy.detail(100L)).thenThrow(feignException(404));

        BizException ex = assertThrows(BizException.class, () -> userAbility.getBuyer(100L));

        assertEquals(404, ex.getCode());
        verify(userProxy).detail(100L);
    }

    @Test
    void getBuyer_shouldTranslate403ToForbidden() {
        when(userProxy.detail(100L)).thenThrow(feignException(403));

        BizException ex = assertThrows(BizException.class, () -> userAbility.getBuyer(100L));

        assertEquals(403, ex.getCode());
    }

    @Test
    void getBuyer_shouldTranslate401ToUnauthorized() {
        when(userProxy.detail(100L)).thenThrow(feignException(401));

        BizException ex = assertThrows(BizException.class, () -> userAbility.getBuyer(100L));

        assertEquals(401, ex.getCode());
    }

    @Test
    void getBuyer_shouldTranslateOtherToInternalError() {
        when(userProxy.detail(100L)).thenThrow(feignException(502));

        BizException ex = assertThrows(BizException.class, () -> userAbility.getBuyer(100L));

        assertEquals(500, ex.getCode());
    }

    @Test
    void getBuyer_shouldThrowNotFoundWhenDataNull() {
        when(userProxy.detail(100L)).thenReturn(new ApiResponse<>(0, "成功", null));

        BizException ex = assertThrows(BizException.class, () -> userAbility.getBuyer(100L));

        assertEquals(404, ex.getCode());
    }
}
