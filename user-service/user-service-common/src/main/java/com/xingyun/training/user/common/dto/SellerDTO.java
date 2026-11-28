package com.xingyun.training.user.common.dto;

import lombok.Data;

@Data
public class SellerDTO {
    private Long sellerId;
    private Long accountId;
    private String name;
    private String phone;
    private String shopName;
    private Integer status;
}
