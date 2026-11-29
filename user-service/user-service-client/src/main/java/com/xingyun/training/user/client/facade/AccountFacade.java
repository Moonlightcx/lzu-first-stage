package com.xingyun.training.user.client.facade;

import com.xingyun.training.user.client.domain.request.account.AccountPageQueryRequest;
import com.xingyun.training.user.client.domain.request.account.ChangePasswordRequest;
import com.xingyun.training.user.client.domain.request.account.CreateAccountRequest;
import com.xingyun.training.user.client.domain.request.account.LoginRequest;
import com.xingyun.training.user.client.domain.request.account.SmsCodeRequest;
import com.xingyun.training.user.client.domain.request.account.UpdateStatusRequest;
import com.xingyun.training.user.client.domain.response.account.AccountResponse;
import com.xingyun.training.user.client.domain.response.account.LoginResponse;
import com.xingyun.training.user.client.domain.response.account.SmsCodeResponse;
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
 * <p> @description 账号对外 Facade：HTTP/Feign 契约。
 *
 * @author : 训练项目组
 * @date : 2026-11-28
 **/
@FeignClient(name = "user-service", contextId = "accountFacade")
public interface AccountFacade {

    /** 创建。 */
    @PostMapping("/api/accounts/create")
    ApiResponse<AccountResponse> create(@RequestBody CreateAccountRequest request);

    /** 登录。 */
    @PostMapping("/api/accounts/login")
    ApiResponse<LoginResponse> login(@RequestBody LoginRequest request);

    /** 登出。 */
    @PostMapping("/api/accounts/logout")
    ApiResponse<Void> logout();

    /** 查询当前用户。 */
    @GetMapping("/api/accounts/me")
    ApiResponse<AccountResponse> me();

    /** 查询详情。 */
    @GetMapping("/api/accounts/{accountId}")
    ApiResponse<AccountResponse> detail(@PathVariable("accountId") Long accountId);

    /** 分页查询。 */
    @GetMapping("/api/accounts/page")
    ApiResponse<PageResult<AccountResponse>> page(
            @RequestParam(name = "page", defaultValue = "1") int page,
            @RequestParam(name = "size", defaultValue = "10") int size,
            @RequestParam(name = "keyword", required = false) String keyword,
            @RequestParam(name = "status", required = false) Integer status);

    /** 修改状态。 */
    @PutMapping("/api/accounts/{accountId}/status")
    ApiResponse<Void> updateStatus(@PathVariable("accountId") Long accountId,
                                   @RequestBody UpdateStatusRequest request);

    /** 修改密码。 */
    @PutMapping("/api/accounts/{accountId}/password")
    ApiResponse<Void> changePassword(@PathVariable("accountId") Long accountId,
                                     @RequestBody ChangePasswordRequest request);

    /**
     * 发送短信验证码（mock 外部短信服务）。
     */
    @PostMapping("/api/accounts/sms-code")
    ApiResponse<SmsCodeResponse> sendSmsCode(@RequestBody SmsCodeRequest request);
}
