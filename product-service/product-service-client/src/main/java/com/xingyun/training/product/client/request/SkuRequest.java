package com.xingyun.training.product.client.request;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class SkuRequest {
    private String spec;
    @NotNull(message = "价格不能为空")
    @Min(value = 0, message = "价格不能为负")
    private Long price;
    @NotNull(message = "库存不能为空")
    @Min(value = 0, message = "库存不能为负")
    private Integer stock;
}
