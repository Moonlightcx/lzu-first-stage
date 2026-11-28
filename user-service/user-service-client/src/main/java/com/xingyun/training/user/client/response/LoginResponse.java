package com.xingyun.training.user.client.response;

import lombok.Data;

/**
 * <p> @description 响应结果。
 *
 * @author : 训练项目组
 * @date : 2026-11-28
 **/
@Data
public class LoginResponse {
    private String token;
    private Long accountId;
    private Long userId;
    private String role;
    private String name;
}
