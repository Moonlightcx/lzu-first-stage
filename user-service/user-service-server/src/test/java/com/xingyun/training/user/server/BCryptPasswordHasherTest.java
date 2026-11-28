package com.xingyun.training.user.server;

import com.xingyun.training.user.infrastructure.security.BCryptPasswordHasher;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class BCryptPasswordHasherTest {

    private final BCryptPasswordHasher hasher = new BCryptPasswordHasher();

    @Test
    void encodeAndMatches() {
        String hash = hasher.encode("123456");
        assertTrue(hasher.matches("123456", hash));
        assertFalse(hasher.matches("654321", hash));
    }
}
