package com.xingyun.training.pay.server;

import com.xingyun.training.pay.application.controller.OrderController;
import com.xingyun.training.pay.application.controller.PaymentController;
import com.xingyun.training.pay.client.facade.OrderFacade;
import com.xingyun.training.pay.client.facade.PaymentFacade;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.ApplicationContext;

import static org.junit.jupiter.api.Assertions.assertNotNull;

/**
 * <p> @description Spring 上下文测试：PayServiceApplicationTests，验证核心 Bean 与上下文真实加载。
 *
 * @author : 训练项目组
 * @date : 2026-11-28
 **/
@SpringBootTest
class PayServiceApplicationTests {

    @Autowired
    private ApplicationContext context;

    @Test
    void contextLoads() {
        assertNotNull(context);
    }

    @Test
    void coreBeansShouldBeLoaded() {
        assertNotNull(context.getBean(OrderController.class));
        assertNotNull(context.getBean(PaymentController.class));
        assertNotNull(context.getBean(OrderFacade.class));
        assertNotNull(context.getBean(PaymentFacade.class));
    }
}
