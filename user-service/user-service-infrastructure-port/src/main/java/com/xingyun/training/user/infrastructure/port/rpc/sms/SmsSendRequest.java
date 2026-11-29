package com.xingyun.training.user.infrastructure.port.rpc.sms;

import lombok.Data;

/**
 * <p> @description 外部短信服务请求。
 *
 * @author : 训练项目组
 * @date : 2026-11-29
 **/
@Data
public class SmsSendRequest {
    /** 手机号 */
    private String phone;
}
