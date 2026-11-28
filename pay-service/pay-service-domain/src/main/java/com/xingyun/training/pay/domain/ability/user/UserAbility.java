package com.xingyun.training.pay.domain.ability.user;

import com.xingyun.training.pay.domain.valueobject.BuyerInfo;

public interface UserAbility {
    BuyerInfo getBuyer(Long buyerId);
}
