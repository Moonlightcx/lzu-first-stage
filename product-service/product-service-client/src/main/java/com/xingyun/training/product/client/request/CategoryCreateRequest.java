package com.xingyun.training.product.client.request;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class CategoryCreateRequest {
    private Long parentId;
    @NotBlank(message = "类目名不能为空")
    private String name;
    private Integer sort;
    private Integer status;
}
