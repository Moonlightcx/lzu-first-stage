package com.xingyun.training.user.domain.model;

import lombok.Data;

@Data
public abstract class BaseEntity {
    private Long id;
    private Long createdAt;
    private Long updatedAt;
    private Integer version;
}
