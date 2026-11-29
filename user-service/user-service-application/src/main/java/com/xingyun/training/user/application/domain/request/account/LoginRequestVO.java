package com.xingyun.training.user.application.domain.request.account;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

/** 登录请求 VO。 */
@Data
public class LoginRequestVO {
    @NotBlank(message = "账号不能为空")
    /** 登录账号 */
    private String account;
    @NotBlank(message = "密码不能为空")
    /** 明文密码 */
    private String password;
}
