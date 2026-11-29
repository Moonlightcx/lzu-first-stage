package com.xingyun.training.user.application.domain.request.account;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

/** 发送短信验证码请求 VO。 */
@Data
public class SmsCodeRequestVO {
    @NotBlank(message = "手机号不能为空")
    /** 手机号 */
    private String phone;
}
