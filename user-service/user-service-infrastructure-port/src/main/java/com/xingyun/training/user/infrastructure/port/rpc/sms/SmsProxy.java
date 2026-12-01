package com.xingyun.training.user.infrastructure.port.rpc.sms;

import com.xingyun.training.user.common.domain.constants.SmsConstants;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

/**
 * <p> @description 外部短信服务代理：演示 infrastructure-port 如何调用外部 HTTP。
 * <p> 默认请求 http://localhost:9999/mock/sms；没有 mock 服务时降级返回 123456，方便本地联调。
 *
 * @author : 训练项目组
 * @date : 2026-11-29
 **/
@Slf4j
@Component
public class SmsProxy {

    private final RestClient restClient;
    private final String url;

    public SmsProxy(@Value("${app.sms.url:" + SmsConstants.DEFAULT_URL + "}") String url) {
        this.restClient = RestClient.create();
        this.url = url;
    }

    /**
     * 调用外部短信服务；失败时降级为 mock 验证码。
     */
    public SmsSendResponse send(SmsSendRequest request) {
        try {
            return restClient.post()
                    .uri(url)
                    .body(request)
                    .retrieve()
                    .body(SmsSendResponse.class);
        } catch (Exception e) {
            log.warn("调用短信服务失败，降级返回 mock 验证码: {}", e.getMessage());
            SmsSendResponse response = new SmsSendResponse();
            response.setCode(SmsConstants.MOCK_CODE);
            return response;
        }
    }
}
