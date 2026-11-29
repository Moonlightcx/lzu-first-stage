package com.xingyun.training.user.application.controller;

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
@RequestMapping("/api/buyers")
public class BuyerController {

    private final BuyerFacade buyerFacade;
    private final BuyerRequestConverter requestConverter;
    private final BuyerVOConverter voConverter;

    public BuyerController(BuyerFacade buyerFacade,
                           BuyerRequestConverter requestConverter,
                           BuyerVOConverter voConverter) {
        this.buyerFacade = buyerFacade;
        this.requestConverter = requestConverter;
        this.voConverter = voConverter;
    }

    /** 注册。 */
    @PostMapping("/register")
    public ApiResponse<BuyerResponseVO> register(@Valid @RequestBody RegisterBuyerRequestVO vo) {
        return ApiResponse.success(voConverter.toVO(buyerFacade.register(requestConverter.toRequest(vo)).getData()));
    }

    /** 当前用户。 */
    @GetMapping("/me")
    public ApiResponse<BuyerResponseVO> me() {
        return ApiResponse.success(voConverter.toVO(buyerFacade.me().getData()));
    }

    /** 按 id 查询详情。 */
    @GetMapping("/{buyerId}")
    public ApiResponse<BuyerResponseVO> detail(@PathVariable("buyerId") Long buyerId) {
        return ApiResponse.success(voConverter.toVO(buyerFacade.detail(buyerId).getData()));
    }

    /** 分页查询买家。 */
    @GetMapping("/page")
    public ApiResponse<PageResult<BuyerResponseVO>> page(
            @RequestParam(name = "page", defaultValue = "1") int page,
            @RequestParam(name = "size", defaultValue = "10") int size,
            @RequestParam(name = "keyword", required = false) String keyword,
            @RequestParam(name = "status", required = false) Integer status) {
        return toVOPage(buyerFacade.page(page, size, keyword, status));
    }

    /** 修改资料。 */
    @PutMapping("/{buyerId}")
    public ApiResponse<BuyerResponseVO> update(@PathVariable("buyerId") Long buyerId,
                                               @Valid @RequestBody UpdateBuyerRequestVO vo) {
        return ApiResponse.success(voConverter.toVO(buyerFacade.update(buyerId, requestConverter.toRequest(vo)).getData()));
    }

    /** 启停。 */
    @PutMapping("/{buyerId}/status")
    public ApiResponse<Void> updateStatus(@PathVariable("buyerId") Long buyerId,
                                          @Valid @RequestBody UpdateBuyerStatusRequestVO vo) {
        return buyerFacade.updateStatus(buyerId, requestConverter.toRequest(vo));
    }

    private ApiResponse<PageResult<BuyerResponseVO>> toVOPage(ApiResponse<PageResult<BuyerResponse>> response) {
        PageResult<BuyerResponse> data = response.getData();
        List<BuyerResponseVO> list = data.getList().stream().map(voConverter::toVO).toList();
        return ApiResponse.success(PageResult.of(list, data.getTotal(), data.getPage(), data.getSize()));
    }
}
