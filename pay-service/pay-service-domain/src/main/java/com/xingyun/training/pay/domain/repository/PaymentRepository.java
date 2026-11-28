package com.xingyun.training.pay.domain.repository;

import com.xingyun.training.pay.domain.model.payment.Payment;

import java.util.Optional;

public interface PaymentRepository {
    Optional<Payment> findByPaymentNo(String paymentNo);
    Optional<Payment> findByOrderNo(String orderNo);
    Payment save(Payment payment);
}
