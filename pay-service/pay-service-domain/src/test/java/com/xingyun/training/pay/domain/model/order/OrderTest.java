package com.xingyun.training.pay.domain.model.order;

import com.xingyun.training.pay.common.model.OrderStatus;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * <p> @description 单元测试：OrderTest。
 *
 * @author : 训练项目组
 * @date : 2026-11-28
 **/
class OrderTest {

    @Test
    void markPaid() {
        Order order = new Order();
        order.setStatus(OrderStatus.CREATED);
        order.markPaid();
        assertEquals(OrderStatus.PAID, order.getStatus());
    }

    @Test
    void cancel() {
        Order order = new Order();
        order.setStatus(OrderStatus.CREATED);
        order.cancel();
        assertEquals(OrderStatus.CANCELLED, order.getStatus());
    }
}
