package com.xingyun.training.product.application.facade.cmd.impl;

import com.xingyun.training.product.application.facade.cmd.SkuCmdFacade;
import com.xingyun.training.product.application.facade.domain.SkuDomainFacade;
import com.xingyun.training.product.client.request.StockDeductRequest;
import org.springframework.stereotype.Service;

/**
 * SKU 写门面实现。
 */
@Service
public class SkuCmdFacadeImpl implements SkuCmdFacade {

    private final SkuDomainFacade skuDomainFacade;

    public SkuCmdFacadeImpl(SkuDomainFacade skuDomainFacade) {
        this.skuDomainFacade = skuDomainFacade;
    }

    @Override
    public boolean deductStock(Long skuId, StockDeductRequest request) {
        return skuDomainFacade.deductStock(skuId, request.getQuantity());
    }
}
