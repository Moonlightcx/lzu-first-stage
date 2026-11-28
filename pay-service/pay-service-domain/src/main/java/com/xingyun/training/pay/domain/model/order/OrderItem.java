package com.xingyun.training.pay.domain.model.order;

import com.xingyun.training.pay.domain.model.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
public class OrderItem extends BaseEntity {
    private Long skuId;
    private String productName;
    private Long price;
    private Integer quantity;
    private Long amount;
}
