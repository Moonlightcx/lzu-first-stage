package com.xingyun.training.product.application.controller;

import com.xingyun.training.product.client.facade.ProductFacade;
import com.xingyun.training.product.client.request.AttributeTemplateCreateRequest;
import com.xingyun.training.product.client.response.AttributeTemplateResponse;
import com.xingyun.training.product.common.domain.constants.ProductApiConstants;
import com.xingyun.training.product.common.domain.response.ApiResponse;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * <p> @description 属性模板 HTTP 控制器。
 *
 * @author : 训练项目组
 * @date : 2026-12-18
 **/
@RestController
public class AttributeTemplateController {

    private final ProductFacade productFacade;

    public AttributeTemplateController(ProductFacade productFacade) {
        this.productFacade = productFacade;
    }

    /** 新增属性模板。 */
    @PostMapping(ProductApiConstants.ATTRIBUTE_TEMPLATE_BASE)
    public ApiResponse<AttributeTemplateResponse> createAttributeTemplate(
            @Valid @RequestBody AttributeTemplateCreateRequest request) {
        return productFacade.createAttributeTemplate(request);
    }

    /** 属性模板列表。 */
    @GetMapping(ProductApiConstants.ATTRIBUTE_TEMPLATE_BASE)
    public ApiResponse<List<AttributeTemplateResponse>> listAttributeTemplates(
            @RequestParam(name = "categoryId", required = false) Long categoryId) {
        return productFacade.listAttributeTemplates(categoryId);
    }
}
