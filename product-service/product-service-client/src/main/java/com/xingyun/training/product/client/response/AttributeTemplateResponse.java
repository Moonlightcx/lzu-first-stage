package com.xingyun.training.product.client.response;

import lombok.Data;

import java.util.List;

/**
 * <p> @description 响应结果。
 *
 * @author : 训练项目组
 * @date : 2026-11-28
 **/
@Data
public class AttributeTemplateResponse {
    private Long id;
    private Long categoryId;
    private String name;
    private List<String> options;
    private Boolean skuDimension;
    private Boolean required;
}
