package com.xingyun.training.pay.domain.model.order;

import com.xingyun.training.pay.common.model.OrderStatus;
import com.xingyun.training.pay.domain.model.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.List;

@Data
@EqualsAndHashCode(callSuper = true)
public class Order extends BaseEntity {
    private String orderNo;
    private Long buyerId;
    private OrderStatus status;
    private Long amount;
    private List<OrderItem> items;

    public void markPaid() {
        this.status = OrderStatus.PAID;
    }

    public void cancel() {
        this.status = OrderStatus.CANCELLED;
    }
}
