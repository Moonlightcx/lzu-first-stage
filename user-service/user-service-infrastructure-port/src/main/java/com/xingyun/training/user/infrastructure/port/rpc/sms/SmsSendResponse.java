package com.xingyun.training.user.infrastructure.port.rpc.sms;

import lombok.Data;

/**
 * <p> @description 外部短信服务响应。
 *
 * @author : 训练项目组
 * @date : 2026-11-29
 **/
@Data
public class SmsSendResponse {
    /** 验证码（mock 服务返回） */
    private String code;
}
