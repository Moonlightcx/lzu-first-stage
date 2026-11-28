package com.xingyun.training.user.client.request;

import lombok.Data;

@Data
public class UpdateBuyerRequest {
    private String name;
    private String phone;
    private Integer cooperationStatus;
}
