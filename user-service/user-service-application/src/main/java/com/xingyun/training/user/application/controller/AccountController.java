package com.xingyun.training.user.application.controller;

import com.xingyun.training.user.application.converter.AccountRequestConverter;
import com.xingyun.training.user.application.converter.AccountVOConverter;
import com.xingyun.training.user.application.domain.request.account.AccountPageQueryRequestVO;
import com.xingyun.training.user.application.domain.request.account.ChangePasswordRequestVO;
import com.xingyun.training.user.application.domain.request.account.CreateAccountRequestVO;
import com.xingyun.training.user.application.domain.request.account.LoginRequestVO;
import com.xingyun.training.user.application.domain.request.account.SmsCodeRequestVO;
import com.xingyun.training.user.application.domain.request.account.UpdateStatusRequestVO;
import com.xingyun.training.user.application.domain.response.account.AccountResponseVO;
import com.xingyun.training.user.application.domain.response.account.LoginResponseVO;
import com.xingyun.training.user.application.domain.response.account.SmsCodeResponseVO;
import com.xingyun.training.user.client.domain.response.account.AccountResponse;
import com.xingyun.training.user.client.domain.response.account.LoginResponse;
import com.xingyun.training.user.client.facade.AccountFacade;
import com.xingyun.training.user.common.domain.dto.PageResult;
import com.xingyun.training.user.common.domain.response.ApiResponse;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * <p> @description 账号 HTTP 控制器：只处理 VO <-> Request/Response 转换和调用 Facade。
 *
 * @author : 训练项目组
 * @date : 2026-11-29
 **/
@RestController
@RequestMapping("/api/accounts")
public class AccountController {

    private final AccountFacade accountFacade;
    private final AccountRequestConverter requestConverter;
    private final AccountVOConverter voConverter;

    public AccountController(AccountFacade accountFacade,
                             AccountRequestConverter requestConverter,
                             AccountVOConverter voConverter) {
        this.accountFacade = accountFacade;
        this.requestConverter = requestConverter;
        this.voConverter = voConverter;
    }

    /** 创建账号。 */
    @PostMapping("/create")
    public ApiResponse<AccountResponseVO> create(@Valid @RequestBody CreateAccountRequestVO vo) {
        ApiResponse<AccountResponse> response = accountFacade.create(requestConverter.toRequest(vo));
        return ApiResponse.success(voConverter.toVO(response.getData()));
    }

    /** 密码登录。 */
    @PostMapping("/login")
    public ApiResponse<LoginResponseVO> login(@Valid @RequestBody LoginRequestVO vo) {
        ApiResponse<LoginResponse> response = accountFacade.login(requestConverter.toRequest(vo));
        return ApiResponse.success(voConverter.toVO(response.getData()));
    }

    /** 登出。 */
    @PostMapping("/logout")
    public ApiResponse<Void> logout() {
        return accountFacade.logout();
    }

    /** 当前用户。 */
    @GetMapping("/me")
    public ApiResponse<AccountResponseVO> me() {
        return ApiResponse.success(voConverter.toVO(accountFacade.me().getData()));
    }

    /** 按 id 查询详情。 */
    @GetMapping("/{accountId}")
    public ApiResponse<AccountResponseVO> detail(@PathVariable("accountId") Long accountId) {
        return ApiResponse.success(voConverter.toVO(accountFacade.detail(accountId).getData()));
    }

    /** 分页查询账号。 */
    @GetMapping("/page")
    public ApiResponse<PageResult<AccountResponseVO>> page(
            @RequestParam(name = "page", defaultValue = "1") int page,
            @RequestParam(name = "size", defaultValue = "10") int size,
            @RequestParam(name = "keyword", required = false) String keyword,
            @RequestParam(name = "status", required = false) Integer status) {
        return toVOPage(accountFacade.page(page, size, keyword, status));
    }

    /** 启停。 */
    @PutMapping("/{accountId}/status")
    public ApiResponse<Void> updateStatus(@PathVariable("accountId") Long accountId,
                                          @Valid @RequestBody UpdateStatusRequestVO vo) {
        return accountFacade.updateStatus(accountId, requestConverter.toRequest(vo));
    }

    /** 修改密码。 */
    @PutMapping("/{accountId}/password")
    public ApiResponse<Void> changePassword(@PathVariable("accountId") Long accountId,
                                            @Valid @RequestBody ChangePasswordRequestVO vo) {
        return accountFacade.changePassword(accountId, requestConverter.toRequest(vo));
    }

    /** 发送短信验证码。 */
    @PostMapping("/sms-code")
    public ApiResponse<SmsCodeResponseVO> sendSmsCode(@Valid @RequestBody SmsCodeRequestVO vo) {
        return ApiResponse.success(voConverter.toVO(accountFacade.sendSmsCode(requestConverter.toRequest(vo)).getData()));
    }

    /** Response 分页转 VO 分页。 */
    private ApiResponse<PageResult<AccountResponseVO>> toVOPage(ApiResponse<PageResult<AccountResponse>> response) {
        PageResult<AccountResponse> data = response.getData();
        List<AccountResponseVO> list = data.getList().stream().map(voConverter::toVO).toList();
        return ApiResponse.success(PageResult.of(list, data.getTotal(), data.getPage(), data.getSize()));
    }
}
