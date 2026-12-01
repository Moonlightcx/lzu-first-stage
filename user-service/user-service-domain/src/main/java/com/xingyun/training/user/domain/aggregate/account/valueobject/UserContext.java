package com.xingyun.training.user.domain.aggregate.account.valueobject;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * <p> @description 登录用户：token 中的用户信息。
 *
 * @author : 训练项目组
 * @date : 2026-11-28
 **/
@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserContext {
    /** 账号 id */
    private Long accountId;
    /** 用户 id（本示例与 accountId 相同） */
    private Long userId;
    /** BUYER / SELLER */
    private String role;
    /** 账号名称 */
    private String name;
}
