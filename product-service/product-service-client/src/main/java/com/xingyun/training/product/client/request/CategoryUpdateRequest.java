package com.xingyun.training.product.client.request;

import lombok.Data;

@Data
public class CategoryUpdateRequest {
    private String name;
    private Integer sort;
    private Integer status;
}
