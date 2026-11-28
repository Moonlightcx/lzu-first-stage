package com.xingyun.training.pay.client.request;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

/**
 * <p> @description 请求参数。
 *
 * @author : 训练项目组
 * @date : 2026-11-28
 **/
@Data
public class CreatePaymentRequest {
    @NotBlank(message = "订单号不能为空")
    private String orderNo;
    private String channel;
}
