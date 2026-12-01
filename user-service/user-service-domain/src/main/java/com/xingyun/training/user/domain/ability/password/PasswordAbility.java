package com.xingyun.training.user.domain.ability.password;

import com.xingyun.training.user.domain.ability.AbilityProviderAware;

/**
 * <p> @description 密码能力：加密/校验。当前实现是 BCrypt，后续可扩展 Argon2、SM3 等实现。
 *
 * @author : 训练项目组
 * @date : 2026-12-01
 **/
public interface PasswordAbility extends AbilityProviderAware {

    /**
     * 加密密码。
     */
    String encode(String raw);

    /**
     * 校验密码。
     */
    boolean matches(String raw, String hash);
}
