package com.xingyun.training.user.application.domain.request.account;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

/**
 * <p> @description 登录请求 VO。
 *
 * @author : 训练项目组
 * @date : 2026-11-29
 **/
@Data
public class LoginRequestVO {
    /** 登录账号 */
    @NotBlank(message = "账号不能为空")
    private String account;

    /** 明文密码 */
    @NotBlank(message = "密码不能为空")
    private String password;
}
