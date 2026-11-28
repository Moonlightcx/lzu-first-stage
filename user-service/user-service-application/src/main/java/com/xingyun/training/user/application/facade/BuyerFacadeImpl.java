package com.xingyun.training.user.application.facade;

import com.xingyun.training.user.application.cmd.BuyerCmdFacade;
import com.xingyun.training.user.application.query.BuyerQueryFacade;
import com.xingyun.training.user.client.facade.BuyerFacade;
import com.xingyun.training.user.client.request.BuyerPageQueryRequest;
import com.xingyun.training.user.client.request.RegisterBuyerRequest;
import com.xingyun.training.user.client.request.UpdateBuyerRequest;
import com.xingyun.training.user.client.request.UpdateStatusRequest;
import com.xingyun.training.user.client.response.BuyerResponse;
import com.xingyun.training.user.common.api.ApiResponse;
import com.xingyun.training.user.common.api.PageResult;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * <p> @description Facade 实现，暴露 HTTP/Feign 契约。
 *
 * @author : 训练项目组
 * @date : 2026-11-28
 **/
@RestController
public class BuyerFacadeImpl implements BuyerFacade {

    private final BuyerCmdFacade buyerCmdFacade;
    private final BuyerQueryFacade buyerQueryFacade;

    public BuyerFacadeImpl(BuyerCmdFacade buyerCmdFacade, BuyerQueryFacade buyerQueryFacade) {
        this.buyerCmdFacade = buyerCmdFacade;
        this.buyerQueryFacade = buyerQueryFacade;
    }

    @Override
    public ApiResponse<BuyerResponse> register(@Valid @RequestBody RegisterBuyerRequest request) {
        return ApiResponse.success(buyerCmdFacade.register(request));
    }

    @Override
    public ApiResponse<BuyerResponse> me() {
        return ApiResponse.success(buyerQueryFacade.me());
    }

    @Override
    public ApiResponse<BuyerResponse> detail(@PathVariable("buyerId") Long buyerId) {
        return ApiResponse.success(buyerQueryFacade.detail(buyerId));
    }

    @Override
    public ApiResponse<PageResult<BuyerResponse>> page(
            @RequestParam(name = "page", defaultValue = "1") int page,
            @RequestParam(name = "size", defaultValue = "10") int size,
            @RequestParam(name = "keyword", required = false) String keyword,
            @RequestParam(name = "status", required = false) Integer status) {
        return ApiResponse.success(buyerQueryFacade.page(page, size, keyword, status));
    }

    @Override
    public ApiResponse<BuyerResponse> update(@PathVariable("buyerId") Long buyerId, @RequestBody UpdateBuyerRequest request) {
        return ApiResponse.success(buyerCmdFacade.update(buyerId, request));
    }

    @Override
    public ApiResponse<Void> updateStatus(@PathVariable("buyerId") Long buyerId, @RequestBody UpdateStatusRequest request) {
        buyerCmdFacade.updateStatus(buyerId, request.getStatus());
        return ApiResponse.success();
    }
}
