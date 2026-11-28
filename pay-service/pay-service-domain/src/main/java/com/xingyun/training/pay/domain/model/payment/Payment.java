package com.xingyun.training.pay.domain.model.payment;

import com.xingyun.training.pay.common.model.PaymentStatus;
import com.xingyun.training.pay.domain.model.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
public class Payment extends BaseEntity {
    private String paymentNo;
    private String orderNo;
    private Long amount;
    private PaymentStatus status;
    private String idempotentKey;
}
