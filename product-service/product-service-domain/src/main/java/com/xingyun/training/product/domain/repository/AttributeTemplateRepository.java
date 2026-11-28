package com.xingyun.training.product.domain.repository;

import com.xingyun.training.product.domain.model.attribute.AttributeTemplate;

import java.util.List;
import java.util.Optional;

public interface AttributeTemplateRepository {
    Optional<AttributeTemplate> findById(Long id);
    List<AttributeTemplate> listByCategoryId(Long categoryId);
    AttributeTemplate save(AttributeTemplate template);
}
