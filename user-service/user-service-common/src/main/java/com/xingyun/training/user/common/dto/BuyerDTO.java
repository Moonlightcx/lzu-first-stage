package com.xingyun.training.user.common.dto;

import lombok.Data;

@Data
public class BuyerDTO {
    private Long buyerId;
    private Long accountId;
    private String name;
    private String phone;
    private Integer status;
    private Integer cooperationStatus;
}
