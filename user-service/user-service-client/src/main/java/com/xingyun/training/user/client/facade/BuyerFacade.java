package com.xingyun.training.user.client.facade;

import com.xingyun.training.user.client.domain.request.buyer.RegisterBuyerRequest;
import com.xingyun.training.user.client.domain.request.buyer.UpdateBuyerRequest;
import com.xingyun.training.user.client.domain.request.account.UpdateStatusRequest;
import com.xingyun.training.user.client.domain.response.buyer.BuyerResponse;
import com.xingyun.training.user.common.domain.response.ApiResponse;
import com.xingyun.training.user.common.domain.dto.PageResult;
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

    /** 注册。 */
    @PostMapping("/api/buyers/register")
    ApiResponse<BuyerResponse> register(@RequestBody RegisterBuyerRequest request);

    /** 查询当前用户。 */
    @GetMapping("/api/buyers/me")
    ApiResponse<BuyerResponse> me();

    /** 查询详情。 */
    @GetMapping("/api/buyers/{buyerId}")
    ApiResponse<BuyerResponse> detail(@PathVariable("buyerId") Long buyerId);

    /** 分页查询。 */
    @GetMapping("/api/buyers/page")
    ApiResponse<PageResult<BuyerResponse>> page(
            @RequestParam(name = "page", defaultValue = "1") int page,
            @RequestParam(name = "size", defaultValue = "10") int size,
            @RequestParam(name = "keyword", required = false) String keyword,
            @RequestParam(name = "status", required = false) Integer status);

    /** 修改资料。 */
    @PutMapping("/api/buyers/{buyerId}")
    ApiResponse<BuyerResponse> update(@PathVariable("buyerId") Long buyerId,
                                      @RequestBody UpdateBuyerRequest request);

    /** 修改状态。 */
    @PutMapping("/api/buyers/{buyerId}/status")
    ApiResponse<Void> updateStatus(@PathVariable("buyerId") Long buyerId,
                                   @RequestBody UpdateStatusRequest request);
}
