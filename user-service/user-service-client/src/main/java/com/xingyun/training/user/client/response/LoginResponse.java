package com.xingyun.training.user.client.response;

import lombok.Data;

@Data
public class LoginResponse {
    private String token;
    private Long accountId;
    private Long userId;
    private String role;
    private String name;
}
