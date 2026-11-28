package com.xingyun.training.user.client.facade;

import com.xingyun.training.user.client.request.AccountPageQueryRequest;
import com.xingyun.training.user.client.request.ChangePasswordRequest;
import com.xingyun.training.user.client.request.CreateAccountRequest;
import com.xingyun.training.user.client.request.LoginRequest;
import com.xingyun.training.user.client.request.UpdateStatusRequest;
import com.xingyun.training.user.client.response.AccountResponse;
import com.xingyun.training.user.client.response.LoginResponse;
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
 * <p> @description 账号对外 Facade：HTTP/Feign 契约。
 *
 * @author : 训练项目组
 * @date : 2026-11-28
 **/
@FeignClient(name = "user-service", contextId = "accountFacade")
public interface AccountFacade {

    @PostMapping("/api/accounts/create")
    ApiResponse<AccountResponse> create(@RequestBody CreateAccountRequest request);

    @PostMapping("/api/accounts/login")
    ApiResponse<LoginResponse> login(@RequestBody LoginRequest request);

    @PostMapping("/api/accounts/logout")
    ApiResponse<Void> logout();

    @GetMapping("/api/accounts/me")
    ApiResponse<AccountResponse> me();

    @GetMapping("/api/accounts/{accountId}")
    ApiResponse<AccountResponse> detail(@PathVariable("accountId") Long accountId);

    @GetMapping("/api/accounts/page")
    ApiResponse<PageResult<AccountResponse>> page(
            @RequestParam(name = "page", defaultValue = "1") int page,
            @RequestParam(name = "size", defaultValue = "10") int size,
            @RequestParam(name = "keyword", required = false) String keyword,
            @RequestParam(name = "status", required = false) Integer status);

    @PutMapping("/api/accounts/{accountId}/status")
    ApiResponse<Void> updateStatus(@PathVariable("accountId") Long accountId,
                                   @RequestBody UpdateStatusRequest request);

    @PutMapping("/api/accounts/{accountId}/password")
    ApiResponse<Void> changePassword(@PathVariable("accountId") Long accountId,
                                     @RequestBody ChangePasswordRequest request);
}
