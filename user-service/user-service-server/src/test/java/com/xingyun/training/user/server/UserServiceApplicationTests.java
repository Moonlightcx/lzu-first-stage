package com.xingyun.training.user.server;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.ApplicationContext;

import static org.junit.jupiter.api.Assertions.assertNotNull;

/**
 * <p> @description Spring 上下文测试：UserServiceApplicationTests，按 given/when/then 组织。
 *
 * @author : 训练项目组
 * @date : 2026-11-28
 **/
@SpringBootTest
class UserServiceApplicationTests {

    @Autowired
    private ApplicationContext applicationContext;

    @Test
    void contextLoads() {
        // Arrange: setup

        // Act: run
        ApplicationContext context = applicationContext;

        // Assert: verify（结果断言 + 交互验证）
        assertNotNull(context);
    }
}
