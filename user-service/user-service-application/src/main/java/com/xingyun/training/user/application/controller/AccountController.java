package com.xingyun.training.user.application.controller;

import com.xingyun.training.user.common.util.ResponseUtil;

import com.xingyun.training.user.common.domain.constants.UserApiConstants;

import com.xingyun.training.user.common.domain.constants.PageConstants;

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
@RequestMapping(UserApiConstants.ACCOUNT_BASE)
public class AccountController {

    private final AccountFacade accountFacade;

    public AccountController(AccountFacade accountFacade) {
        this.accountFacade = accountFacade;
    }

    /** 创建账号。 */
    @PostMapping(UserApiConstants.PATH_CREATE)
    public ApiResponse<AccountResponseVO> create(@Valid @RequestBody CreateAccountRequestVO vo) {
        ApiResponse<AccountResponse> response = accountFacade.create(AccountRequestConverter.INSTANCE.toRequest(vo));
        return ResponseUtil.success(AccountVOConverter.INSTANCE.toVO(response.getData()));
    }

    /** 密码登录。 */
    @PostMapping(UserApiConstants.PATH_LOGIN)
    public ApiResponse<LoginResponseVO> login(@Valid @RequestBody LoginRequestVO vo) {
        ApiResponse<LoginResponse> response = accountFacade.login(AccountRequestConverter.INSTANCE.toRequest(vo));
        return ResponseUtil.success(AccountVOConverter.INSTANCE.toVO(response.getData()));
    }

    /** 登出。 */
    @PostMapping(UserApiConstants.PATH_LOGOUT)
    public ApiResponse<Void> logout() {
        return accountFacade.logout();
    }

    /** 当前用户。 */
    @GetMapping(UserApiConstants.PATH_ME)
    public ApiResponse<AccountResponseVO> me() {
        return ResponseUtil.success(AccountVOConverter.INSTANCE.toVO(accountFacade.me().getData()));
    }

    /** 按 id 查询详情。 */
    @GetMapping(UserApiConstants.PATH_ACCOUNT_DETAIL)
    public ApiResponse<AccountResponseVO> detail(@PathVariable(UserApiConstants.VAR_ACCOUNT_ID) Long accountId) {
        return ResponseUtil.success(AccountVOConverter.INSTANCE.toVO(accountFacade.detail(accountId).getData()));
    }

    /** 分页查询账号。 */
    @GetMapping(UserApiConstants.PATH_PAGE)
    public ApiResponse<PageResult<AccountResponseVO>> page(
            @RequestParam(name = PageConstants.PARAM_PAGE, defaultValue = PageConstants.DEFAULT_PAGE_TEXT) int page,
            @RequestParam(name = PageConstants.PARAM_SIZE, defaultValue = PageConstants.DEFAULT_SIZE_TEXT) int size,
            @RequestParam(name = PageConstants.PARAM_KEYWORD, required = false) String keyword,
            @RequestParam(name = PageConstants.PARAM_STATUS, required = false) Integer status) {
        return toVOPage(accountFacade.page(page, size, keyword, status));
    }

    /** 启停。 */
    @PutMapping(UserApiConstants.PATH_ACCOUNT_STATUS)
    public ApiResponse<Void> updateStatus(@PathVariable(UserApiConstants.VAR_ACCOUNT_ID) Long accountId,
                                          @Valid @RequestBody UpdateStatusRequestVO vo) {
        return accountFacade.updateStatus(accountId, AccountRequestConverter.INSTANCE.toRequest(vo));
    }

    /** 修改密码。 */
    @PutMapping(UserApiConstants.PATH_ACCOUNT_PASSWORD)
    public ApiResponse<Void> changePassword(@PathVariable(UserApiConstants.VAR_ACCOUNT_ID) Long accountId,
                                            @Valid @RequestBody ChangePasswordRequestVO vo) {
        return accountFacade.changePassword(accountId, AccountRequestConverter.INSTANCE.toRequest(vo));
    }

    /** 发送短信验证码。 */
    @PostMapping(UserApiConstants.PATH_ACCOUNT_SMS_CODE)
    public ApiResponse<SmsCodeResponseVO> sendSmsCode(@Valid @RequestBody SmsCodeRequestVO vo) {
        return ResponseUtil.success(AccountVOConverter.INSTANCE.toVO(accountFacade.sendSmsCode(AccountRequestConverter.INSTANCE.toRequest(vo)).getData()));
    }

    /** Response 分页转 VO 分页。 */
    private ApiResponse<PageResult<AccountResponseVO>> toVOPage(ApiResponse<PageResult<AccountResponse>> response) {
        PageResult<AccountResponse> data = response.getData();
        List<AccountResponseVO> list = data.getList().stream().map(AccountVOConverter.INSTANCE::toVO).toList();
        return ResponseUtil.success(PageResult.of(list, data.getTotal(), data.getPage(), data.getSize()));
    }
}
