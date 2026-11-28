package com.xingyun.training.product.domain.model.attribute;

import com.xingyun.training.product.domain.model.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.List;

@Data
@EqualsAndHashCode(callSuper = true)
public class AttributeTemplate extends BaseEntity {
    private Long categoryId;
    private String name;
    private List<String> options;
    private Boolean skuDimension;
    private Boolean required;
}
