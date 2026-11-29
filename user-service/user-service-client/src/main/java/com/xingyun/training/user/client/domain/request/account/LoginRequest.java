package com.xingyun.training.user.client.domain.request.account;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

/**
 * <p> @description 密码登录请求。
 *
 * @author : 训练项目组
 * @date : 2026-11-29
 **/
@Data
public class LoginRequest {
    /** 登录账号（账号/手机号/邮箱） */
    @NotBlank(message = "账号不能为空")
    private String account;

    /** 明文密码，只在传输层出现，不落库 */
    @NotBlank(message = "密码不能为空")
    private String password;
}
