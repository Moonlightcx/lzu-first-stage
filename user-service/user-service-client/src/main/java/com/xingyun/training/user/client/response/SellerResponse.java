package com.xingyun.training.user.client.response;

import lombok.Data;

@Data
public class SellerResponse {
    private Long sellerId;
    private Long accountId;
    private String name;
    private String phone;
    private String shopName;
    private Integer status;
}
