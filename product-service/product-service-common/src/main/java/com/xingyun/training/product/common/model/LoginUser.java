package com.xingyun.training.product.common.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class LoginUser {
    private Long accountId;
    private Long userId;
    private String role;
    private String name;
}
