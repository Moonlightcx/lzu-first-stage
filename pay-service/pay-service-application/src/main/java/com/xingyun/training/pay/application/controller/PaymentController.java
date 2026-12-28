package com.xingyun.training.pay.application.controller;

import com.xingyun.training.pay.application.converter.PaymentRequestConverter;
import com.xingyun.training.pay.application.converter.PaymentVOConverter;
import com.xingyun.training.pay.application.domain.request.payment.CreatePaymentRequestVO;
import com.xingyun.training.pay.application.domain.response.payment.PaymentResponseVO;
import com.xingyun.training.pay.client.facade.PaymentFacade;
import com.xingyun.training.pay.client.response.PaymentResponse;
import com.xingyun.training.pay.common.domain.response.ApiResponse;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * <p> @description 支付 HTTP 入口：@Valid 校验 + VO↔Request/Response 转换，零业务逻辑。
 *
 * @author : 训练项目组
 * @date : 2026-11-28
 **/
@RestController
@RequestMapping("/api/payments")
public class PaymentController {

    private final PaymentFacade paymentFacade;

    public PaymentController(PaymentFacade paymentFacade) {
        this.paymentFacade = paymentFacade;
    }

    @PostMapping
    public ApiResponse<PaymentResponseVO> create(@Valid @RequestBody CreatePaymentRequestVO vo) {
        PaymentResponse response = paymentFacade.create(PaymentRequestConverter.INSTANCE.toRequest(vo)).getData();
        return ApiResponse.success(PaymentVOConverter.INSTANCE.toVO(response));
    }

    @GetMapping("/{paymentNo}")
    public ApiResponse<PaymentResponseVO> detail(@PathVariable("paymentNo") String paymentNo) {
        return ApiResponse.success(PaymentVOConverter.INSTANCE.toVO(paymentFacade.detail(paymentNo).getData()));
    }

    @PostMapping("/{paymentNo}/mock-success")
    public ApiResponse<PaymentResponseVO> mockSuccess(@PathVariable("paymentNo") String paymentNo) {
        return ApiResponse.success(PaymentVOConverter.INSTANCE.toVO(paymentFacade.mockSuccess(paymentNo).getData()));
    }
}
