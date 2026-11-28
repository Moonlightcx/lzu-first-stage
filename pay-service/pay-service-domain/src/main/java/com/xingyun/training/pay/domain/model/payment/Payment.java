package com.xingyun.training.pay.domain.model.payment;

import com.xingyun.training.pay.common.model.PaymentStatus;
import com.xingyun.training.pay.domain.model.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * <p> @description 支付单聚合根。
 *
 * @author : 训练项目组
 * @date : 2026-11-28
 **/
@Data
@EqualsAndHashCode(callSuper = true)
public class Payment extends BaseEntity {
    private String paymentNo;
    private String orderNo;
    private Long amount;
    private PaymentStatus status;
    private String idempotentKey;
}
