package com.xingyun.training.user.infrastructure.port.security;

import com.xingyun.training.user.domain.aggregate.account.valueobject.LoginUser;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * <p> @description 单元测试：JwtTokenServiceTest。
 *
 * @author : 训练项目组
 * @date : 2026-11-28
 **/
class JwtTokenServiceTest {

    private final JwtTokenService tokenService =
            new JwtTokenService("training-user-service-secret-key-32bytes!!", 60);

    @Test
    void issueAndParse() {
        LoginUser loginUser = new LoginUser(1L, 1L, "BUYER", "张三");
        LoginUser parsed = tokenService.parse(tokenService.issue(loginUser));
        assertEquals(1L, parsed.getAccountId());
        assertEquals(1L, parsed.getUserId());
        assertEquals("BUYER", parsed.getRole());
        assertEquals("张三", parsed.getName());
    }
}
