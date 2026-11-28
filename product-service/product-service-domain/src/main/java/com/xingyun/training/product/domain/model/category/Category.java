package com.xingyun.training.product.domain.model.category;

import com.xingyun.training.product.common.model.CommonStatus;
import com.xingyun.training.product.domain.model.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * <p> @description 类目聚合根：树、层级、状态。
 *
 * @author : 训练项目组
 * @date : 2026-11-28
 **/
@Data
@EqualsAndHashCode(callSuper = true)
public class Category extends BaseEntity {
    private Long parentId;
    private String name;
    private Integer level;
    private Integer sort;
    private CommonStatus status;
}
