package com.xingyun.training.pay.client.response;

import lombok.Data;

@Data
public class OrderItemResponse {
    private Long skuId;
    private String productName;
    private Long price;
    private Integer quantity;
    private Long amount;
}
