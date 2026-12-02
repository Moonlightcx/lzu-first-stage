package com.xingyun.training.user.application.domain.response.account;

import lombok.Data;

/**
 * <p> @description 登录响应 VO。
 *
 * @author : 训练项目组
 * @date : 2026-11-29
 **/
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
