package com.xingyun.training.user.domain.aggregate.account.valueobject;

import com.xingyun.training.user.domain.service.PasswordHasher;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * <p> @description 密码值对象：只保存 BCrypt hash。
 *
 * @author : 训练项目组
 * @date : 2026-11-28
 **/
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Password {

    /** BCrypt hash，禁止保存明文 */
    private String hash;

    public static Password of(String hash) {
        return new Password(hash);
    }

    public boolean matches(String raw, PasswordHasher hasher) {
        return hash != null && hasher.matches(raw, hash);
    }
}
