package com.xingyun.training.pay.domain.service;

import com.xingyun.training.pay.domain.aggregate.order.entity.OrderItem;
import com.xingyun.training.pay.domain.aggregate.order.root.Order;

import java.util.List;

/**
 * <p> @description 订单领域服务：计价与状态校验等静态纯函数。
 *
 * @author : 训练项目组
 * @date : 2026-11-28
 **/
public final class OrderDomainService {

    private OrderDomainService() {
    }

    public static long calcItemAmount(long price, int quantity) {
        return 0L;
    }

    public static long calcOrderAmount(List<OrderItem> items) {
        return 0L;
    }

    public static void assertCanPay(Order order) {
        throw new UnsupportedOperationException("TODO: 会话4 实现");
    }

    public static void assertCanCancel(Order order) {
        throw new UnsupportedOperationException("TODO: 会话4 实现");
    }
}
