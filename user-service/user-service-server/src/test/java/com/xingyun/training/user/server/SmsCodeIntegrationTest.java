package com.xingyun.training.user.server;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.http.ResponseEntity;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * <p> @description 集成测试：短信验证码接口集成测试，验证 infrastructure-port 的外部调用示例，按 AAA（Arrange / Act / Assert）组织。
 *
 * @author : 训练项目组
 * @date : 2026-11-29
 **/
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class SmsCodeIntegrationTest {

    @LocalServerPort
    private int port;

    @Autowired
    private TestRestTemplate restTemplate;

    @Autowired
    private ObjectMapper objectMapper;

    /**
     * mock 短信服务未启动时，SmsProxy 降级返回 123456。
     */
    @Test
    void sendSmsCodeFallback() throws Exception {
        // Arrange: setup
        String phone = "13800000001";

        // Act: run
        ResponseEntity<String> response = restTemplate.postForEntity(
                "http://localhost:" + port + "/api/accounts/sms-code",
                Map.of("phone", phone),
                String.class);
        // Assert: verify（结果断言 + 交互验证）
        assertEquals(200, response.getStatusCode().value());
        JsonNode body = objectMapper.readTree(response.getBody());
        assertEquals(0, body.path("code").asInt());
        assertEquals("123456", body.path("data").path("code").asText());
    }
}
