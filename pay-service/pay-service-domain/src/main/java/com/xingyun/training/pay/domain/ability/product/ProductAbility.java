package com.xingyun.training.pay.domain.ability.product;

import com.xingyun.training.pay.domain.valueobject.SkuInfo;

public interface ProductAbility {
    SkuInfo getSku(Long skuId);
    boolean deductStock(Long skuId, int quantity);
}
