package com.xingyun.training.user.application.domain.request.account;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

/** 创建账号请求 VO。 */
@Data
public class CreateAccountRequestVO {
    @NotBlank(message = "账号不能为空")
    /** 登录账号 */
    private String account;
    @NotBlank(message = "密码不能为空")
    /** 明文密码 */
    private String password;
    @NotBlank(message = "名称不能为空")
    /** 名称 */
    private String name;
    /** 手机号 */
    private String phone;
    @NotBlank(message = "角色不能为空")
    /** 角色 */
    private String role;
}
