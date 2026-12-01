package com.xingyun.training.user.server;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

/**
 * <p> @description 单元测试：BuyerRegisterIntegrationTest。
 *
 * @author : 训练项目组
 * @date : 2026-11-28
 **/
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class BuyerRegisterIntegrationTest {

    @LocalServerPort
    private int port;

    @Autowired
    private TestRestTemplate restTemplate;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void registerLoginAndQueryMe() throws Exception {
        // Arrange: setup
        long nano = System.nanoTime();
        String account = "buyer" + nano;
        String phone = "138" + String.format("%08d", Math.abs(nano % 100_000_000));

        Map<String, Object> register = Map.of(
                "account", account,
                "password", "123456",
                "name", "张三",
                "phone", phone
        );
        // Act: run
        ResponseEntity<String> registerResponse = restTemplate.postForEntity(
                url("/api/buyers/register"), register, String.class);
        // Assert: verify（结果断言 + 交互验证）
        assertEquals(200, registerResponse.getStatusCode().value());

        JsonNode registerBody = objectMapper.readTree(registerResponse.getBody());
        assertEquals(0, registerBody.path("code").asInt());
        assertFalse(registerBody.path("data").path("buyerId").isMissingNode());

        Map<String, Object> login = Map.of("account", account, "password", "123456");
        ResponseEntity<String> loginResponse = restTemplate.postForEntity(
                url("/api/accounts/login"), login, String.class);
        assertEquals(200, loginResponse.getStatusCode().value());

        JsonNode loginBody = objectMapper.readTree(loginResponse.getBody());
        assertEquals(0, loginBody.path("code").asInt());
        String token = loginBody.path("data").path("token").asText();
        assertFalse(token.isBlank());

        HttpHeaders headers = new HttpHeaders();
        headers.setBearerAuth(token);
        headers.setContentType(MediaType.APPLICATION_JSON);
        ResponseEntity<String> meResponse = restTemplate.exchange(
                url("/api/buyers/me"), HttpMethod.GET, new HttpEntity<>(headers), String.class);
        assertEquals(200, meResponse.getStatusCode().value());

        JsonNode meBody = objectMapper.readTree(meResponse.getBody());
        assertEquals(0, meBody.path("code").asInt());
        assertEquals("张三", meBody.path("data").path("name").asText());
        assertEquals(loginBody.path("data").path("accountId").asLong(),
                meBody.path("data").path("accountId").asLong());
    }

    private String url(String path) {
        return "http://localhost:" + port + path;
    }
}
