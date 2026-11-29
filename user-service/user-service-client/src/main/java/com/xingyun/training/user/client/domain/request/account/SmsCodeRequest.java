package com.xingyun.training.user.client.domain.request.account;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

/**
 * <p> @description 发送短信验证码请求。
 *
 * @author : 训练项目组
 * @date : 2026-11-29
 **/
@Data
public class SmsCodeRequest {
    /** 手机号 */
    @NotBlank(message = "手机号不能为空")
    private String phone;
}
