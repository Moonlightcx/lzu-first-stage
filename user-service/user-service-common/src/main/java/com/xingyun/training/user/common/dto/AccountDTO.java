package com.xingyun.training.user.common.dto;

import lombok.Data;

@Data
public class AccountDTO {
    private Long accountId;
    private String account;
    private String name;
    private String phone;
    private Integer status;
    private String role;
}
