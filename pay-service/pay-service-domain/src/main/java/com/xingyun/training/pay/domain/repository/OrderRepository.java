package com.xingyun.training.pay.domain.repository;

import com.xingyun.training.pay.common.api.PageResult;
import com.xingyun.training.pay.common.model.OrderStatus;
import com.xingyun.training.pay.domain.model.order.Order;

import java.util.Optional;

public interface OrderRepository {
    Optional<Order> findByOrderNo(String orderNo);
    PageResult<Order> page(Long buyerId, int page, int size, OrderStatus status);
    Order save(Order order);
    void updateStatus(String orderNo, OrderStatus status);
}
