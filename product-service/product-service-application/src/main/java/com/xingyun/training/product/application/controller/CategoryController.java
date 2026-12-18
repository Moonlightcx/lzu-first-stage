package com.xingyun.training.product.application.controller;

import com.xingyun.training.product.client.facade.ProductFacade;
import com.xingyun.training.product.client.request.CategoryCreateRequest;
import com.xingyun.training.product.client.request.CategoryUpdateRequest;
import com.xingyun.training.product.client.response.CategoryResponse;
import com.xingyun.training.product.common.domain.constants.ProductApiConstants;
import com.xingyun.training.product.common.domain.response.ApiResponse;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * <p> @description 类目 HTTP 控制器。
 *
 * @author : 训练项目组
 * @date : 2026-12-18
 **/
@RestController
public class CategoryController {

    private final ProductFacade productFacade;

    public CategoryController(ProductFacade productFacade) {
        this.productFacade = productFacade;
    }

    /** 新增类目。 */
    @PostMapping(ProductApiConstants.CATEGORY_BASE)
    public ApiResponse<CategoryResponse> createCategory(@Valid @RequestBody CategoryCreateRequest request) {
        return productFacade.createCategory(request);
    }

    /** 修改类目。 */
    @PutMapping(ProductApiConstants.CATEGORY_BASE + ProductApiConstants.PATH_DETAIL)
    public ApiResponse<CategoryResponse> updateCategory(@PathVariable(ProductApiConstants.VAR_ID) Long id,
                                                        @RequestBody CategoryUpdateRequest request) {
        return productFacade.updateCategory(id, request);
    }

    /** 类目树。 */
    @GetMapping(ProductApiConstants.CATEGORY_TREE)
    public ApiResponse<List<CategoryResponse>> categoryTree() {
        return productFacade.categoryTree();
    }
}
