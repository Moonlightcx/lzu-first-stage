package com.xingyun.training.user.client.domain.request.account;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

/**
 * <p> @description 修改密码请求。
 *
 * @author : 训练项目组
 * @date : 2026-11-29
 **/
@Data
public class ChangePasswordRequest {
    /** 原密码，用于校验身份 */
    @NotBlank(message = "原密码不能为空")
    private String oldPassword;

    /** 新密码，服务端 BCrypt 后入库 */
    @NotBlank(message = "新密码不能为空")
    private String newPassword;
}
