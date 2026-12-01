package com.xingyun.training.user.application.controller;

import com.xingyun.training.user.common.util.ResponseUtil;

import com.xingyun.training.user.common.domain.constants.UserApiConstants;

import com.xingyun.training.user.common.domain.constants.PageConstants;

import com.xingyun.training.user.application.converter.SellerRequestConverter;
import com.xingyun.training.user.application.converter.SellerVOConverter;
import com.xingyun.training.user.application.domain.request.seller.RegisterSellerRequestVO;
import com.xingyun.training.user.application.domain.request.seller.UpdateSellerRequestVO;
import com.xingyun.training.user.application.domain.request.seller.UpdateSellerStatusRequestVO;
import com.xingyun.training.user.application.domain.response.seller.SellerResponseVO;
import com.xingyun.training.user.client.domain.response.seller.SellerResponse;
import com.xingyun.training.user.client.facade.SellerFacade;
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
 * <p> @description 卖家 HTTP 控制器。
 *
 * @author : 训练项目组
 * @date : 2026-11-29
 **/
@RestController
@RequestMapping(UserApiConstants.SELLER_BASE)
public class SellerController {

    private final SellerFacade sellerFacade;

    public SellerController(SellerFacade sellerFacade) {
        this.sellerFacade = sellerFacade;
    }

    /** 注册。 */
    @PostMapping(UserApiConstants.PATH_REGISTER)
    public ApiResponse<SellerResponseVO> register(@Valid @RequestBody RegisterSellerRequestVO vo) {
        return ResponseUtil.success(SellerVOConverter.INSTANCE.toVO(sellerFacade.register(SellerRequestConverter.INSTANCE.toRequest(vo)).getData()));
    }

    /** 当前用户。 */
    @GetMapping(UserApiConstants.PATH_ME)
    public ApiResponse<SellerResponseVO> me() {
        return ResponseUtil.success(SellerVOConverter.INSTANCE.toVO(sellerFacade.me().getData()));
    }

    /** 按 id 查询详情。 */
    @GetMapping(UserApiConstants.PATH_SELLER_DETAIL)
    public ApiResponse<SellerResponseVO> detail(@PathVariable(UserApiConstants.VAR_SELLER_ID) Long sellerId) {
        return ResponseUtil.success(SellerVOConverter.INSTANCE.toVO(sellerFacade.detail(sellerId).getData()));
    }

    /** 分页查询卖家。 */
    @GetMapping(UserApiConstants.PATH_PAGE)
    public ApiResponse<PageResult<SellerResponseVO>> page(
            @RequestParam(name = PageConstants.PARAM_PAGE, defaultValue = PageConstants.DEFAULT_PAGE_TEXT) int page,
            @RequestParam(name = PageConstants.PARAM_SIZE, defaultValue = PageConstants.DEFAULT_SIZE_TEXT) int size,
            @RequestParam(name = PageConstants.PARAM_KEYWORD, required = false) String keyword,
            @RequestParam(name = PageConstants.PARAM_STATUS, required = false) Integer status) {
        return toVOPage(sellerFacade.page(page, size, keyword, status));
    }

    /** 修改资料。 */
    @PutMapping(UserApiConstants.PATH_SELLER_DETAIL)
    public ApiResponse<SellerResponseVO> update(@PathVariable(UserApiConstants.VAR_SELLER_ID) Long sellerId,
                                                @Valid @RequestBody UpdateSellerRequestVO vo) {
        return ResponseUtil.success(SellerVOConverter.INSTANCE.toVO(sellerFacade.update(sellerId, SellerRequestConverter.INSTANCE.toRequest(vo)).getData()));
    }

    /** 启停。 */
    @PutMapping(UserApiConstants.PATH_SELLER_STATUS)
    public ApiResponse<Void> updateStatus(@PathVariable(UserApiConstants.VAR_SELLER_ID) Long sellerId,
                                          @Valid @RequestBody UpdateSellerStatusRequestVO vo) {
        return sellerFacade.updateStatus(sellerId, SellerRequestConverter.INSTANCE.toRequest(vo));
    }

    private ApiResponse<PageResult<SellerResponseVO>> toVOPage(ApiResponse<PageResult<SellerResponse>> response) {
        PageResult<SellerResponse> data = response.getData();
        List<SellerResponseVO> list = data.getList().stream().map(SellerVOConverter.INSTANCE::toVO).toList();
        return ResponseUtil.success(PageResult.of(list, data.getTotal(), data.getPage(), data.getSize()));
    }
}
