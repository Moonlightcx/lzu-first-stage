package com.xingyun.training.pay.domain.valueobject;

import lombok.Data;

@Data
public class BuyerInfo {
    private Long buyerId;
    private Long accountId;
    private String name;
    private Integer status;
}
