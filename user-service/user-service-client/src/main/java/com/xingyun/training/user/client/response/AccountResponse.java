package com.xingyun.training.user.client.response;

import lombok.Data;

@Data
public class AccountResponse {
    private Long accountId;
    private String account;
    private String name;
    private String phone;
    private Integer status;
    private String role;
}
