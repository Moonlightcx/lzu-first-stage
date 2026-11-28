package com.xingyun.training.product.domain.model.category;

import com.xingyun.training.product.common.model.CommonStatus;
import com.xingyun.training.product.domain.model.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
public class Category extends BaseEntity {
    private Long parentId;
    private String name;
    private Integer level;
    private Integer sort;
    private CommonStatus status;
}
