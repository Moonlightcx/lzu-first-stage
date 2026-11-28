package com.xingyun.training.user.client.response;

import lombok.Data;

@Data
public class BuyerResponse {
    private Long buyerId;
    private Long accountId;
    private String name;
    private String phone;
    private Integer status;
    private Integer cooperationStatus;
}
