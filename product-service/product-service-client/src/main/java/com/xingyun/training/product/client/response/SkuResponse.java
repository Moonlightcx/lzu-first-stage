package com.xingyun.training.product.client.response;

import lombok.Data;

@Data
public class SkuResponse {
    private Long id;
    private Long productId;
    private String spec;
    private Long price;
    private Integer stock;
    private Integer status;
}
