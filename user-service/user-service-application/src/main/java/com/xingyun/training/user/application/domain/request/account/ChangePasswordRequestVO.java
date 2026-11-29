package com.xingyun.training.user.application.domain.request.account;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

/** 修改密码请求 VO。 */
@Data
public class ChangePasswordRequestVO {
    @NotBlank(message = "原密码不能为空")
    /** 原密码 */
    private String oldPassword;
    @NotBlank(message = "新密码不能为空")
    /** 新密码 */
    private String newPassword;
}
