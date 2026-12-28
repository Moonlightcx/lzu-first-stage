package com.xingyun.training.pay.application.controller;

import com.xingyun.training.pay.application.converter.OrderRequestConverter;
import com.xingyun.training.pay.application.converter.OrderVOConverter;
import com.xingyun.training.pay.application.domain.request.order.CreateOrderRequestVO;
import com.xingyun.training.pay.application.domain.response.order.OrderResponseVO;
import com.xingyun.training.pay.client.facade.OrderFacade;
import com.xingyun.training.pay.client.response.OrderResponse;
import com.xingyun.training.pay.common.domain.dto.PageResult;
import com.xingyun.training.pay.common.domain.response.ApiResponse;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * <p> @description 订单 HTTP 入口：@Valid 校验 + VO↔Request/Response 转换，零业务逻辑。
 *
 * @author : 训练项目组
 * @date : 2026-11-28
 **/
@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final OrderFacade orderFacade;

    public OrderController(OrderFacade orderFacade) {
        this.orderFacade = orderFacade;
    }

    @PostMapping
    public ApiResponse<OrderResponseVO> create(@Valid @RequestBody CreateOrderRequestVO vo) {
        OrderResponse response = orderFacade.create(OrderRequestConverter.INSTANCE.toRequest(vo)).getData();
        return ApiResponse.success(OrderVOConverter.INSTANCE.toVO(response));
    }

    @GetMapping("/{orderNo}")
    public ApiResponse<OrderResponseVO> detail(@PathVariable("orderNo") String orderNo) {
        return ApiResponse.success(OrderVOConverter.INSTANCE.toVO(orderFacade.detail(orderNo).getData()));
    }

    @GetMapping("/page")
    public ApiResponse<PageResult<OrderResponseVO>> page(
            @RequestParam(name = "page", defaultValue = "1") int page,
            @RequestParam(name = "size", defaultValue = "10") int size,
            @RequestParam(name = "status", required = false) String status) {
        PageResult<OrderResponse> data = orderFacade.page(page, size, status).getData();
        List<OrderResponseVO> list = data.getList().stream().map(OrderVOConverter.INSTANCE::toVO).toList();
        return ApiResponse.success(PageResult.of(list, data.getTotal(), data.getPage(), data.getSize()));
    }

    @PostMapping("/{orderNo}/cancel")
    public ApiResponse<Void> cancel(@PathVariable("orderNo") String orderNo) {
        return orderFacade.cancel(orderNo);
    }
}
