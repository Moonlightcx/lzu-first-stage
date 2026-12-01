package com.xingyun.training.user.application.controller;

import com.xingyun.training.user.common.util.ResponseUtil;

import com.xingyun.training.user.common.domain.constants.UserApiConstants;

import com.xingyun.training.user.common.domain.constants.PageConstants;

import com.xingyun.training.user.application.converter.BuyerRequestConverter;
import com.xingyun.training.user.application.converter.BuyerVOConverter;
import com.xingyun.training.user.application.domain.request.buyer.RegisterBuyerRequestVO;
import com.xingyun.training.user.application.domain.request.buyer.UpdateBuyerRequestVO;
import com.xingyun.training.user.application.domain.request.buyer.UpdateBuyerStatusRequestVO;
import com.xingyun.training.user.application.domain.response.buyer.BuyerResponseVO;
import com.xingyun.training.user.client.domain.response.buyer.BuyerResponse;
import com.xingyun.training.user.client.facade.BuyerFacade;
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
 * <p> @description 买家 HTTP 控制器。
 *
 * @author : 训练项目组
 * @date : 2026-11-29
 **/
@RestController
@RequestMapping(UserApiConstants.BUYER_BASE)
public class BuyerController {

    private final BuyerFacade buyerFacade;

    public BuyerController(BuyerFacade buyerFacade) {
        this.buyerFacade = buyerFacade;
    }

    /** 注册。 */
    @PostMapping(UserApiConstants.PATH_REGISTER)
    public ApiResponse<BuyerResponseVO> register(@Valid @RequestBody RegisterBuyerRequestVO vo) {
        return ResponseUtil.success(BuyerVOConverter.INSTANCE.toVO(buyerFacade.register(BuyerRequestConverter.INSTANCE.toRequest(vo)).getData()));
    }

    /** 当前用户。 */
    @GetMapping(UserApiConstants.PATH_ME)
    public ApiResponse<BuyerResponseVO> me() {
        return ResponseUtil.success(BuyerVOConverter.INSTANCE.toVO(buyerFacade.me().getData()));
    }

    /** 按 id 查询详情。 */
    @GetMapping(UserApiConstants.PATH_BUYER_DETAIL)
    public ApiResponse<BuyerResponseVO> detail(@PathVariable(UserApiConstants.VAR_BUYER_ID) Long buyerId) {
        return ResponseUtil.success(BuyerVOConverter.INSTANCE.toVO(buyerFacade.detail(buyerId).getData()));
    }

    /** 分页查询买家。 */
    @GetMapping(UserApiConstants.PATH_PAGE)
    public ApiResponse<PageResult<BuyerResponseVO>> page(
            @RequestParam(name = PageConstants.PARAM_PAGE, defaultValue = PageConstants.DEFAULT_PAGE_TEXT) int page,
            @RequestParam(name = PageConstants.PARAM_SIZE, defaultValue = PageConstants.DEFAULT_SIZE_TEXT) int size,
            @RequestParam(name = PageConstants.PARAM_KEYWORD, required = false) String keyword,
            @RequestParam(name = PageConstants.PARAM_STATUS, required = false) Integer status) {
        return toVOPage(buyerFacade.page(page, size, keyword, status));
    }

    /** 修改资料。 */
    @PutMapping(UserApiConstants.PATH_BUYER_DETAIL)
    public ApiResponse<BuyerResponseVO> update(@PathVariable(UserApiConstants.VAR_BUYER_ID) Long buyerId,
                                               @Valid @RequestBody UpdateBuyerRequestVO vo) {
        return ResponseUtil.success(BuyerVOConverter.INSTANCE.toVO(buyerFacade.update(buyerId, BuyerRequestConverter.INSTANCE.toRequest(vo)).getData()));
    }

    /** 启停。 */
    @PutMapping(UserApiConstants.PATH_BUYER_STATUS)
    public ApiResponse<Void> updateStatus(@PathVariable(UserApiConstants.VAR_BUYER_ID) Long buyerId,
                                          @Valid @RequestBody UpdateBuyerStatusRequestVO vo) {
        return buyerFacade.updateStatus(buyerId, BuyerRequestConverter.INSTANCE.toRequest(vo));
    }

    private ApiResponse<PageResult<BuyerResponseVO>> toVOPage(ApiResponse<PageResult<BuyerResponse>> response) {
        PageResult<BuyerResponse> data = response.getData();
        List<BuyerResponseVO> list = data.getList().stream().map(BuyerVOConverter.INSTANCE::toVO).toList();
        return ResponseUtil.success(PageResult.of(list, data.getTotal(), data.getPage(), data.getSize()));
    }
}
