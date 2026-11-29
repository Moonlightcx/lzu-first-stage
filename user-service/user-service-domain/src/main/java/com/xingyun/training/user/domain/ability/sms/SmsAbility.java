package com.xingyun.training.user.domain.ability.sms;

/**
 * <p> @description 短信能力端口：发送验证码，具体实现在 infrastructure-port。
 *
 * @author : 训练项目组
 * @date : 2026-11-29
 **/
public interface SmsAbility {

    /**
     * 发送验证码，返回 mock/真实服务生成的验证码。
     */
    String sendCode(String phone);
}
