package com.xingyun.training.pay.client.request;

import jakarta.validation.constraints.NotEmpty;
import lombok.Data;

import java.util.List;

/**
 * <p> @description 请求参数。
 *
 * @author : 训练项目组
 * @date : 2026-11-28
 **/
@Data
public class CreateOrderRequest {
    @NotEmpty(message = "至少一个商品")
    private List<OrderItemRequest> items;
}
