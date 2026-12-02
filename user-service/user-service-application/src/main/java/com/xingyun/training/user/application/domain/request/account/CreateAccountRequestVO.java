package com.xingyun.training.user.application.domain.request.account;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

/**
 * <p> @description 创建账号请求 VO。
 *
 * @author : 训练项目组
 * @date : 2026-11-29
 **/
@Data
public class CreateAccountRequestVO {
    /** 登录账号 */
    @NotBlank(message = "账号不能为空")
    private String account;

    /** 明文密码 */
    @NotBlank(message = "密码不能为空")
    private String password;

    /** 名称 */
    @NotBlank(message = "名称不能为空")
    private String name;

    /** 手机号 */
    private String phone;

    /** 角色 */
    @NotBlank(message = "角色不能为空")
    private String role;
}
