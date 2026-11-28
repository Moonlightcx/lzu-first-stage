package com.xingyun.training.user.client.facade;

import com.xingyun.training.user.client.request.BuyerPageQueryRequest;
import com.xingyun.training.user.client.request.RegisterBuyerRequest;
import com.xingyun.training.user.client.request.UpdateBuyerRequest;
import com.xingyun.training.user.client.request.UpdateStatusRequest;
import com.xingyun.training.user.client.response.BuyerResponse;
import com.xingyun.training.user.common.api.ApiResponse;
import com.xingyun.training.user.common.api.PageResult;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

/**
 * <p> @description 买家对外 Facade：HTTP/Feign 契约。
 *
 * @author : 训练项目组
 * @date : 2026-11-28
 **/
@FeignClient(name = "user-service", contextId = "buyerFacade")
public interface BuyerFacade {

    @PostMapping("/api/buyers/register")
    ApiResponse<BuyerResponse> register(@RequestBody RegisterBuyerRequest request);

    @GetMapping("/api/buyers/me")
    ApiResponse<BuyerResponse> me();

    @GetMapping("/api/buyers/{buyerId}")
    ApiResponse<BuyerResponse> detail(@PathVariable("buyerId") Long buyerId);

    @GetMapping("/api/buyers/page")
    ApiResponse<PageResult<BuyerResponse>> page(
            @RequestParam(name = "page", defaultValue = "1") int page,
            @RequestParam(name = "size", defaultValue = "10") int size,
            @RequestParam(name = "keyword", required = false) String keyword,
            @RequestParam(name = "status", required = false) Integer status);

    @PutMapping("/api/buyers/{buyerId}")
    ApiResponse<BuyerResponse> update(@PathVariable("buyerId") Long buyerId,
                                      @RequestBody UpdateBuyerRequest request);

    @PutMapping("/api/buyers/{buyerId}/status")
    ApiResponse<Void> updateStatus(@PathVariable("buyerId") Long buyerId,
                                   @RequestBody UpdateStatusRequest request);
}
