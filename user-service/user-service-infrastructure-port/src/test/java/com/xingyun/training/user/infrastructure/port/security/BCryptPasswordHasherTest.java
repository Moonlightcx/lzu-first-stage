package com.xingyun.training.user.infrastructure.port.security;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * <p> @description 单元测试：BCryptPasswordHasherTest。
 *
 * @author : 训练项目组
 * @date : 2026-11-28
 **/
class BCryptPasswordHasherTest {

    private final BCryptPasswordHasher hasher = new BCryptPasswordHasher();

    @Test
    void encodeAndMatches() {
        String hash = hasher.encode("123456");
        assertTrue(hasher.matches("123456", hash));
        assertFalse(hasher.matches("654321", hash));
    }
}
