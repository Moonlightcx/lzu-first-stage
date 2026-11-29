package com.xingyun.training.user.common.domain.dto.account;

import lombok.Data;

/**
 * <p> @description 账号 DTO，供 client/application 层传递。
 *
 * @author : 训练项目组
 * @date : 2026-11-29
 **/
@Data
public class AccountDTO {
    /** 账号 id */
    private Long accountId;
    /** 登录账号 */
    private String account;
    /** 账号名称 */
    private String name;
    /** 手机号（脱敏） */
    private String phone;
    /** 1 启用，0 禁用 */
    private Integer status;
    /** BUYER / SELLER */
    private String role;
}
