package com.xingyun.training.user.application.facade;

import com.xingyun.training.user.application.cmd.SellerCmdFacade;
import com.xingyun.training.user.application.query.SellerQueryFacade;
import com.xingyun.training.user.client.facade.SellerFacade;
import com.xingyun.training.user.client.request.RegisterSellerRequest;
import com.xingyun.training.user.client.request.UpdateSellerRequest;
import com.xingyun.training.user.client.request.UpdateStatusRequest;
import com.xingyun.training.user.client.response.SellerResponse;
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
public class SellerFacadeImpl implements SellerFacade {

    private final SellerCmdFacade sellerCmdFacade;
    private final SellerQueryFacade sellerQueryFacade;

    public SellerFacadeImpl(SellerCmdFacade sellerCmdFacade, SellerQueryFacade sellerQueryFacade) {
        this.sellerCmdFacade = sellerCmdFacade;
        this.sellerQueryFacade = sellerQueryFacade;
    }

    @Override
    public ApiResponse<SellerResponse> register(@Valid @RequestBody RegisterSellerRequest request) {
        return ApiResponse.success(sellerCmdFacade.register(request));
    }

    @Override
    public ApiResponse<SellerResponse> me() {
        return ApiResponse.success(sellerQueryFacade.me());
    }

    @Override
    public ApiResponse<SellerResponse> detail(@PathVariable("sellerId") Long sellerId) {
        return ApiResponse.success(sellerQueryFacade.detail(sellerId));
    }

    @Override
    public ApiResponse<PageResult<SellerResponse>> page(
            @RequestParam(name = "page", defaultValue = "1") int page,
            @RequestParam(name = "size", defaultValue = "10") int size,
            @RequestParam(name = "keyword", required = false) String keyword,
            @RequestParam(name = "status", required = false) Integer status) {
        return ApiResponse.success(sellerQueryFacade.page(page, size, keyword, status));
    }

    @Override
    public ApiResponse<SellerResponse> update(@PathVariable("sellerId") Long sellerId, @RequestBody UpdateSellerRequest request) {
        return ApiResponse.success(sellerCmdFacade.update(sellerId, request));
    }

    @Override
    public ApiResponse<Void> updateStatus(@PathVariable("sellerId") Long sellerId, @RequestBody UpdateStatusRequest request) {
        sellerCmdFacade.updateStatus(sellerId, request.getStatus());
        return ApiResponse.success();
    }
}
