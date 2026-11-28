package com.xingyun.training.product.domain.repository;

import com.xingyun.training.product.domain.model.category.Category;

import java.util.List;
import java.util.Optional;

public interface CategoryRepository {
    Optional<Category> findById(Long id);
    List<Category> findAll();
    Category save(Category category);
    void update(Category category);
    boolean existsSiblingName(Long parentId, String name, Long excludeId);
}
