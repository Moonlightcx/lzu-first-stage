package com.xingyun.training.user.application.domain.response.account;

import lombok.Data;

/**
 * <p> @description 短信验证码响应 VO。
 *
 * @author : 训练项目组
 * @date : 2026-11-29
 **/
@Data
public class SmsCodeResponseVO {
    /** 验证码 */
    private String code;
}
