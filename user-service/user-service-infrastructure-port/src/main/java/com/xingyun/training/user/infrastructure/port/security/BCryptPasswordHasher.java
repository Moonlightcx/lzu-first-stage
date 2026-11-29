package com.xingyun.training.user.infrastructure.port.security;

import com.xingyun.training.user.domain.service.PasswordHasher;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Component;

/**
 * <p> @description BCrypt 密码实现。
 *
 * @author : 训练项目组
 * @date : 2026-11-28
 **/
@Component
public class BCryptPasswordHasher implements PasswordHasher {

    private final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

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
