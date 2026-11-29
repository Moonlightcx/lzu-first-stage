package com.xingyun.training.user.application.domain.response.account;

import lombok.Data;

/** 短信验证码响应 VO。 */
@Data
public class SmsCodeResponseVO {
    /** 验证码 */
    private String code;
}
