package com.xingyun.training.product.client.response;

import lombok.Data;

import java.util.List;
import java.util.Map;

@Data
public class ProductResponse {
    private Long id;
    private String name;
    private Long categoryId;
    private String status;
    private Map<String, String> attributes;
    private List<SkuResponse> skus;
}
