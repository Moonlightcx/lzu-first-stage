package com.xingyun.training.user.application.domain.response.account;

import lombok.Data;

/**
 * <p> @description 账号响应 VO。
 *
 * @author : 训练项目组
 * @date : 2026-11-29
 **/
@Data
public class AccountResponseVO {
    /** 账号 id */
    private Long accountId;
    /** 登录账号 */
    private String account;
    /** 名称 */
    private String name;
    /** 手机号 */
    private String phone;
    /** 状态 */
    private Integer status;
    /** 角色 */
    private String role;
}
