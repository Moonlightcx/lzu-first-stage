package com.xingyun.training.user.domain.service;

/**
 * <p> @description 领域服务/端口。
 *
 * @author : 训练项目组
 * @date : 2026-11-28
 **/
public interface PasswordHasher {
    /** 加密密码。 */
    String encode(String raw);
    /** 校验密码。 */

    boolean matches(String raw, String hash);
}
