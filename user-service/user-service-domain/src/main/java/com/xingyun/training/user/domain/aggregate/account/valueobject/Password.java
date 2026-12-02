package com.xingyun.training.user.domain.aggregate.account.valueobject;

import com.xingyun.training.user.domain.ability.password.PasswordAbility;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * <p> @description 密码值对象：只保存密码 hash，不绑定具体加密算法。
 *
 * @author : 训练项目组
 * @date : 2026-11-28
 **/
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Password {

    /** 密码 hash，禁止保存明文 */
    private String hash;

    /**
     * 根据密码 hash 构造密码值对象。
     */
    public static Password of(String hash) {
        return new Password(hash);
    }

    /**
     * 校验明文密码与当前 hash 是否匹配。
     */
    public boolean matches(String raw, PasswordAbility passwordAbility) {
        return hash != null && passwordAbility.matches(raw, hash);
    }
}
