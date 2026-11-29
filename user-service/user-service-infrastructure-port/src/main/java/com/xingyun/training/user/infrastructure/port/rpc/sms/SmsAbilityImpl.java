package com.xingyun.training.user.infrastructure.port.rpc.sms;

import com.xingyun.training.user.domain.ability.sms.SmsAbility;
import org.springframework.stereotype.Service;

/**
 * <p> @description 短信能力实现：把领域端口适配到外部短信代理。
 *
 * @author : 训练项目组
 * @date : 2026-11-29
 **/
@Service
public class SmsAbilityImpl implements SmsAbility {

    private final SmsProxy smsProxy;

    public SmsAbilityImpl(SmsProxy smsProxy) {
        this.smsProxy = smsProxy;
    }

    /** 发送验证码。 */
    @Override
    public String sendCode(String phone) {
        SmsSendRequest request = new SmsSendRequest();
        request.setPhone(phone);
        SmsSendResponse response = smsProxy.send(request);
        return response == null ? null : response.getCode();
    }
}
