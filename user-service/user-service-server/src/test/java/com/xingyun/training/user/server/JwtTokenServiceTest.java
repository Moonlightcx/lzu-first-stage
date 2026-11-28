package com.xingyun.training.user.server;

import com.xingyun.training.user.common.model.LoginUser;
import com.xingyun.training.user.infrastructure.security.JwtTokenService;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class JwtTokenServiceTest {

    private final JwtTokenService tokenService =
            new JwtTokenService("training-user-service-secret-key-32bytes!!", 60);

    @Test
    void issueAndParse() {
        LoginUser loginUser = new LoginUser(1L, 1L, "BUYER", "张三");
        String token = tokenService.issue(loginUser);
        LoginUser parsed = tokenService.parse(token);
        assertEquals(1L, parsed.getAccountId());
        assertEquals(1L, parsed.getUserId());
        assertEquals("BUYER", parsed.getRole());
        assertEquals("张三", parsed.getName());
    }
}
