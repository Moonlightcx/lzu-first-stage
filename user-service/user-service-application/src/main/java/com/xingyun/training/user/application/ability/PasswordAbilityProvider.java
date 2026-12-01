package com.xingyun.training.user.application.ability;

import com.xingyun.training.user.common.exception.BizException;
import com.xingyun.training.user.common.exception.UserServiceErrorCode;
import com.xingyun.training.user.domain.ability.AbilityConstants;
import com.xingyun.training.user.domain.ability.password.PasswordAbility;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Objects;

/**
 * <p> @description 密码能力提供者：按 provider 选择实现，默认 BCrypt。
 *
 * @author : 训练项目组
 * @date : 2026-12-01
 **/
@Component
public class PasswordAbilityProvider {

    /** 所有 PasswordAbility 实现 */
    private final List<PasswordAbility> abilities;

    public PasswordAbilityProvider(List<PasswordAbility> abilities) {
        this.abilities = abilities;
    }

    /**
     * 默认实现：BCrypt。
     */
    public PasswordAbility getDefault() {
        return get(AbilityConstants.BCRYPT);
    }

    /**
     * 按 provider 获取实现。
     */
    public PasswordAbility get(String provider) {
        return abilities.stream()
                .filter(ability -> Objects.equals(ability.provider(), provider))
                .findFirst()
                .orElseThrow(() -> new BizException(UserServiceErrorCode.PASSWORD_ABILITY_NOT_FOUND));
    }
}
