package com.xingyun.training.product.application.controller;

import com.xingyun.training.product.client.facade.ProductFacade;
import com.xingyun.training.product.client.request.ProductCreateRequest;
import com.xingyun.training.product.client.response.ProductResponse;
import com.xingyun.training.product.common.domain.constants.ProductApiConstants;
import com.xingyun.training.product.common.domain.dto.PageResult;
import com.xingyun.training.product.common.domain.response.ApiResponse;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * <p> @description 商品 HTTP 控制器。
 *
 * @author : 训练项目组
 * @date : 2026-12-18
 **/
@RestController
public class ProductController {

    private final ProductFacade productFacade;

    public ProductController(ProductFacade productFacade) {
        this.productFacade = productFacade;
    }

    /** 发布商品。 */
    @PostMapping(ProductApiConstants.PRODUCT_BASE)
    public ApiResponse<ProductResponse> createProduct(@Valid @RequestBody ProductCreateRequest request) {
        return productFacade.createProduct(request);
    }

    /** 商品详情。 */
    @GetMapping(ProductApiConstants.PRODUCT_BASE + ProductApiConstants.PATH_DETAIL)
    public ApiResponse<ProductResponse> detail(@PathVariable(ProductApiConstants.VAR_ID) Long id) {
        return productFacade.detail(id);
    }

    /** 商品分页。 */
    @GetMapping(ProductApiConstants.PRODUCT_PAGE)
    public ApiResponse<PageResult<ProductResponse>> page(
            @RequestParam(name = "page", defaultValue = "1") int page,
            @RequestParam(name = "size", defaultValue = "10") int size,
            @RequestParam(name = "keyword", required = false) String keyword,
            @RequestParam(name = "status", required = false) String status,
            @RequestParam(name = "categoryId", required = false) Long categoryId) {
        return productFacade.page(page, size, keyword, status, categoryId);
    }

    /** 上架。 */
    @PutMapping(ProductApiConstants.PRODUCT_BASE + ProductApiConstants.PATH_ON)
    public ApiResponse<Void> onShelf(@PathVariable(ProductApiConstants.VAR_ID) Long id) {
        return productFacade.onShelf(id);
    }

    /** 下架。 */
    @PutMapping(ProductApiConstants.PRODUCT_BASE + ProductApiConstants.PATH_OFF)
    public ApiResponse<Void> offShelf(@PathVariable(ProductApiConstants.VAR_ID) Long id) {
        return productFacade.offShelf(id);
    }
}
