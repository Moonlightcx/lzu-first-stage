package com.xingyun.training.pay.client.response;

import lombok.Data;

@Data
public class PaymentResponse {
    private String paymentNo;
    private String orderNo;
    private Long amount;
    private String status;
}
