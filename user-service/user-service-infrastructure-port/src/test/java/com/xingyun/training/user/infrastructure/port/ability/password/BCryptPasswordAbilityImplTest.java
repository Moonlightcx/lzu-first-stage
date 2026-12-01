package com.xingyun.training.user.infrastructure.port.ability.password;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * <p> @description 单元测试：BCryptPasswordAbilityImplTest，按 given/when/then 组织。
 *
 * @author : 训练项目组
 * @date : 2026-11-28
 **/
class BCryptPasswordAbilityImplTest {

    private final BCryptPasswordAbilityImpl passwordAbility = new BCryptPasswordAbilityImpl();

    @Test
    void encodeAndMatches() {
        // given
        String raw = "123456";

        // when
        String hash = passwordAbility.encode(raw);

        // then
        assertTrue(passwordAbility.matches(raw, hash));
        assertFalse(passwordAbility.matches("654321", hash));
    }
}
