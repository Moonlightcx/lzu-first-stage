package com.xingyun.training.pay.client.response;

import lombok.Data;

/**
 * <p> @description 响应结果。
 *
 * @author : 训练项目组
 * @date : 2026-11-28
 **/
@Data
public class OrderItemResponse {
    private Long skuId;
    private String productName;
    private Long price;
    private Integer quantity;
    private Long amount;
}
