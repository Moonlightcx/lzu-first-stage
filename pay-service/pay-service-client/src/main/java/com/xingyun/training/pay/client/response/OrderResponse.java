package com.xingyun.training.pay.client.response;

import lombok.Data;

import java.util.List;

/**
 * <p> @description 响应结果。
 *
 * @author : 训练项目组
 * @date : 2026-11-28
 **/
@Data
public class OrderResponse {
    private String orderNo;
    private Long buyerId;
    private String status;
    private Long amount;
    private List<OrderItemResponse> items;
    private Long createdAt;
}
