package com.xingyun.training.user.client.request;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class CreateAccountRequest {
    @NotBlank(message = "账号不能为空")
    private String account;

    @NotBlank(message = "密码不能为空")
    private String password;

    @NotBlank(message = "名称不能为空")
    private String name;

    private String phone;

    @NotBlank(message = "角色不能为空")
    private String role;
}
