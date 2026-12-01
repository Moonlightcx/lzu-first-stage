package com.xingyun.training.user.application.ability;

import com.xingyun.training.user.common.exception.BizException;
import com.xingyun.training.user.common.exception.UserServiceErrorCode;
import com.xingyun.training.user.domain.ability.AbilityConstants;
import com.xingyun.training.user.domain.ability.token.TokenAbility;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Objects;

/**
 * <p> @description Token 能力提供者：按 provider 选择实现，默认 JWT；后续新增实现只需注册 Bean。
 *
 * @author : 训练项目组
 * @date : 2026-12-01
 **/
@Component
public class TokenAbilityProvider {

    /** 所有 TokenAbility 实现 */
    private final List<TokenAbility> abilities;

    public TokenAbilityProvider(List<TokenAbility> abilities) {
        this.abilities = abilities;
    }

    /**
     * 默认实现：JWT。
     */
    public TokenAbility getDefault() {
        return get(AbilityConstants.JWT);
    }

    /**
     * 按 provider 获取实现。
     */
    public TokenAbility get(String provider) {
        return abilities.stream()
                .filter(ability -> Objects.equals(ability.provider(), provider))
                .findFirst()
                .orElseThrow(() -> new BizException(UserServiceErrorCode.TOKEN_ABILITY_NOT_FOUND));
    }
}
