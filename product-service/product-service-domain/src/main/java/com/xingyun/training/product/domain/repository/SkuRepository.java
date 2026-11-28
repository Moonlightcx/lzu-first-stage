package com.xingyun.training.product.domain.repository;

import com.xingyun.training.product.domain.model.product.Sku;

import java.util.Optional;

public interface SkuRepository {
    Optional<Sku> findById(Long id);
    Sku save(Sku sku);
    boolean deductStock(Long skuId, int quantity);
}
