package com.xingyun.training.user.domain.ability.token;

import com.xingyun.training.user.domain.ability.AbilityProviderAware;
import com.xingyun.training.user.domain.aggregate.account.valueobject.UserContext;

/**
 * <p> @description Token 能力：签发/解析登录态。当前实现是 JWT，后续可扩展 Redis、OAuth2 等实现。
 *
 * @author : 训练项目组
 * @date : 2026-12-01
 **/
public interface TokenAbility extends AbilityProviderAware {

    /**
     * 签发 token。
     */
    String issue(UserContext userContext);

    /**
     * 解析 token。
     */
    UserContext parse(String token);
}
