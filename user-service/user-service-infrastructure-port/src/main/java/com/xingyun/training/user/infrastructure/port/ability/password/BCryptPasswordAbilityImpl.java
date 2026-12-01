package com.xingyun.training.user.infrastructure.port.ability.password;

import com.xingyun.training.user.domain.ability.AbilityConstants;
import com.xingyun.training.user.domain.ability.password.PasswordAbility;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Component;

/**
 * <p> @description BCrypt PasswordAbility 实现。
 *
 * @author : 训练项目组
 * @date : 2026-11-28
 **/
@Component
public class BCryptPasswordAbilityImpl implements PasswordAbility {

    private final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

    /**
     * ability 实现标识：bcrypt。
     */
    @Override
    public String provider() {
        return AbilityConstants.BCRYPT;
    }

    /** 加密密码。 */
    @Override
    public String encode(String raw) {
        return encoder.encode(raw);
    }

    /** 校验密码。 */
    @Override
    public boolean matches(String raw, String hash) {
        return encoder.matches(raw, hash);
    }
}
