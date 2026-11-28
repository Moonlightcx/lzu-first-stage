package com.xingyun.training.pay.client.response;

import lombok.Data;

import java.util.List;

@Data
public class OrderResponse {
    private String orderNo;
    private Long buyerId;
    private String status;
    private Long amount;
    private List<OrderItemResponse> items;
    private Long createdAt;
}
