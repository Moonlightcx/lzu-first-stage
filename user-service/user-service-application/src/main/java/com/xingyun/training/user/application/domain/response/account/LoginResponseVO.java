package com.xingyun.training.user.application.domain.response.account;

import lombok.Data;

/** 登录响应 VO。 */
@Data
public class LoginResponseVO {
    /** JWT */
    private String token;
    /** 账号 id */
    private Long accountId;
    /** 用户 id */
    private Long userId;
    /** 角色 */
    private String role;
    /** 名称 */
    private String name;
}
