package com.xingyun.training.product.application.controller;

import com.xingyun.training.product.client.facade.ProductFacade;
import com.xingyun.training.product.client.request.StockDeductRequest;
import com.xingyun.training.product.client.response.SkuResponse;
import com.xingyun.training.product.common.domain.constants.ProductApiConstants;
import com.xingyun.training.product.common.domain.response.ApiResponse;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * <p> @description SKU 内部接口控制器（供 W3 交易侧调用）。
 *
 * @author : 训练项目组
 * @date : 2026-12-18
 **/
@RestController
@RequestMapping(ProductApiConstants.SKU_INTERNAL_BASE)
public class SkuInternalController {

    private final ProductFacade productFacade;

    public SkuInternalController(ProductFacade productFacade) {
        this.productFacade = productFacade;
    }

    /** 规格查询（实时价/库存/可售）。 */
    @GetMapping(ProductApiConstants.PATH_SKU_DETAIL)
    public ApiResponse<SkuResponse> getSku(@PathVariable(ProductApiConstants.VAR_SKU_ID) Long skuId) {
        return productFacade.getSku(skuId);
    }

    /** 扣库存（条件更新防超卖）。 */
    @PostMapping(ProductApiConstants.PATH_DEDUCT)
    public ApiResponse<Boolean> deductStock(@PathVariable(ProductApiConstants.VAR_SKU_ID) Long skuId,
                                            @Valid @RequestBody StockDeductRequest request) {
        return productFacade.deductStock(skuId, request);
    }
}
