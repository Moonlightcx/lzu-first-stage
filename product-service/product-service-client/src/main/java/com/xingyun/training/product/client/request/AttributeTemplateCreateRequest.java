package com.xingyun.training.product.client.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.List;

/**
 * <p> @description 请求参数。
 *
 * @author : 训练项目组
 * @date : 2026-11-28
 **/
@Data
public class AttributeTemplateCreateRequest {
    @NotNull(message = "类目不能为空")
    private Long categoryId;
    @NotBlank(message = "属性名不能为空")
    private String name;
    private List<String> options;
    private Boolean skuDimension;
    private Boolean required;
}
