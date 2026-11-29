package com.xingyun.training.user.client.domain.response.account;

import lombok.Data;

/**
 * <p> @description 发送短信验证码响应。
 *
 * @author : 训练项目组
 * @date : 2026-11-29
 **/
@Data
public class SmsCodeResponse {
    /** 验证码（mock 环境返回） */
    private String code;
}
