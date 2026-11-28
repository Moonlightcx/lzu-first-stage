package com.xingyun.training.product.domain.model.product;

import com.xingyun.training.product.domain.model.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
public class Sku extends BaseEntity {
    private Long productId;
    private String spec;
    private Long price;
    private Integer stock;
    private Integer status;
}
