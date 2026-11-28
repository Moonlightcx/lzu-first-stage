package com.xingyun.training.pay.client.request;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class CreatePaymentRequest {
    @NotBlank(message = "订单号不能为空")
    private String orderNo;
    private String channel;
}
