package com.xingyun.training.user.client.request;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class RegisterBuyerRequest {
    @NotBlank(message = "账号不能为空")
    private String account;

    @NotBlank(message = "密码不能为空")
    private String password;

    @NotBlank(message = "姓名不能为空")
    private String name;

    @NotBlank(message = "手机号不能为空")
    private String phone;
}
