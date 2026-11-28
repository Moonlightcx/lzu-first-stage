package com.xingyun.training.product.domain.repository;

import com.xingyun.training.product.common.api.PageResult;
import com.xingyun.training.product.common.model.ProductStatus;
import com.xingyun.training.product.domain.model.product.Product;

import java.util.Optional;

public interface ProductRepository {
    Optional<Product> findById(Long id);
    PageResult<Product> page(int page, int size, String keyword, ProductStatus status);
    Product save(Product product);
    void updateStatus(Long id, ProductStatus status);
}
