package com.xingyun.training.pay.domain.valueobject;

import lombok.Data;

@Data
public class SkuInfo {
    private Long skuId;
    private Long productId;
    private String productName;
    private Long price;
    private Integer stock;
    private Integer status;
}
