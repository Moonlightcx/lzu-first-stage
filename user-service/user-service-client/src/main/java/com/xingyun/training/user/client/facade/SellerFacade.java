package com.xingyun.training.user.client.facade;

import com.xingyun.training.user.client.domain.request.seller.RegisterSellerRequest;
import com.xingyun.training.user.client.domain.request.seller.UpdateSellerRequest;
import com.xingyun.training.user.client.domain.request.account.UpdateStatusRequest;
import com.xingyun.training.user.client.domain.response.seller.SellerResponse;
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
 * <p> @description 卖家对外 Facade：HTTP/Feign 契约。
 *
 * @author : 训练项目组
 * @date : 2026-11-28
 **/
@FeignClient(name = "user-service", contextId = "sellerFacade")
public interface SellerFacade {

    /** 注册。 */
    @PostMapping("/api/sellers/register")
    ApiResponse<SellerResponse> register(@RequestBody RegisterSellerRequest request);

    /** 查询当前用户。 */
    @GetMapping("/api/sellers/me")
    ApiResponse<SellerResponse> me();

    /** 查询详情。 */
    @GetMapping("/api/sellers/{sellerId}")
    ApiResponse<SellerResponse> detail(@PathVariable("sellerId") Long sellerId);

    /** 分页查询。 */
    @GetMapping("/api/sellers/page")
    ApiResponse<PageResult<SellerResponse>> page(
            @RequestParam(name = "page", defaultValue = "1") int page,
            @RequestParam(name = "size", defaultValue = "10") int size,
            @RequestParam(name = "keyword", required = false) String keyword,
            @RequestParam(name = "status", required = false) Integer status);

    /** 修改资料。 */
    @PutMapping("/api/sellers/{sellerId}")
    ApiResponse<SellerResponse> update(@PathVariable("sellerId") Long sellerId,
                                       @RequestBody UpdateSellerRequest request);

    /** 修改状态。 */
    @PutMapping("/api/sellers/{sellerId}/status")
    ApiResponse<Void> updateStatus(@PathVariable("sellerId") Long sellerId,
                                   @RequestBody UpdateStatusRequest request);
}
