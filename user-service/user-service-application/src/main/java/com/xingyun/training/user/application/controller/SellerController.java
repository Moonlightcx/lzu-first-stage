package com.xingyun.training.user.application.controller;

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
@RequestMapping("/api/sellers")
public class SellerController {

    private final SellerFacade sellerFacade;
    private final SellerRequestConverter requestConverter;
    private final SellerVOConverter voConverter;

    public SellerController(SellerFacade sellerFacade,
                            SellerRequestConverter requestConverter,
                            SellerVOConverter voConverter) {
        this.sellerFacade = sellerFacade;
        this.requestConverter = requestConverter;
        this.voConverter = voConverter;
    }

    /** 注册。 */
    @PostMapping("/register")
    public ApiResponse<SellerResponseVO> register(@Valid @RequestBody RegisterSellerRequestVO vo) {
        return ApiResponse.success(voConverter.toVO(sellerFacade.register(requestConverter.toRequest(vo)).getData()));
    }

    /** 当前用户。 */
    @GetMapping("/me")
    public ApiResponse<SellerResponseVO> me() {
        return ApiResponse.success(voConverter.toVO(sellerFacade.me().getData()));
    }

    /** 按 id 查询详情。 */
    @GetMapping("/{sellerId}")
    public ApiResponse<SellerResponseVO> detail(@PathVariable("sellerId") Long sellerId) {
        return ApiResponse.success(voConverter.toVO(sellerFacade.detail(sellerId).getData()));
    }

    /** 分页查询卖家。 */
    @GetMapping("/page")
    public ApiResponse<PageResult<SellerResponseVO>> page(
            @RequestParam(name = "page", defaultValue = "1") int page,
            @RequestParam(name = "size", defaultValue = "10") int size,
            @RequestParam(name = "keyword", required = false) String keyword,
            @RequestParam(name = "status", required = false) Integer status) {
        return toVOPage(sellerFacade.page(page, size, keyword, status));
    }

    /** 修改资料。 */
    @PutMapping("/{sellerId}")
    public ApiResponse<SellerResponseVO> update(@PathVariable("sellerId") Long sellerId,
                                                @Valid @RequestBody UpdateSellerRequestVO vo) {
        return ApiResponse.success(voConverter.toVO(sellerFacade.update(sellerId, requestConverter.toRequest(vo)).getData()));
    }

    /** 启停。 */
    @PutMapping("/{sellerId}/status")
    public ApiResponse<Void> updateStatus(@PathVariable("sellerId") Long sellerId,
                                          @Valid @RequestBody UpdateSellerStatusRequestVO vo) {
        return sellerFacade.updateStatus(sellerId, requestConverter.toRequest(vo));
    }

    private ApiResponse<PageResult<SellerResponseVO>> toVOPage(ApiResponse<PageResult<SellerResponse>> response) {
        PageResult<SellerResponse> data = response.getData();
        List<SellerResponseVO> list = data.getList().stream().map(voConverter::toVO).toList();
        return ApiResponse.success(PageResult.of(list, data.getTotal(), data.getPage(), data.getSize()));
    }
}
