package com.xingyun.training.pay.client.request;

import jakarta.validation.constraints.NotEmpty;
import lombok.Data;

import java.util.List;

@Data
public class CreateOrderRequest {
    @NotEmpty(message = "至少一个商品")
    private List<OrderItemRequest> items;
}
