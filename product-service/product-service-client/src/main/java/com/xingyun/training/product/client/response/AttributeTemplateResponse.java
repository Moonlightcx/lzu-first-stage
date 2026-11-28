package com.xingyun.training.product.client.response;

import lombok.Data;

import java.util.List;

@Data
public class AttributeTemplateResponse {
    private Long id;
    private Long categoryId;
    private String name;
    private List<String> options;
    private Boolean skuDimension;
    private Boolean required;
}
