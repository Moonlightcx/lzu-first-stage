package com.xingyun.training.product.client.request;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

/**
 * <p> @description 请求参数。
 *
 * @author : 训练项目组
 * @date : 2026-11-28
 **/
@Data
public class CategoryCreateRequest {
    private Long parentId;
    @NotBlank(message = "类目名不能为空")
    private String name;
    private Integer sort;
    private Integer status;
}
