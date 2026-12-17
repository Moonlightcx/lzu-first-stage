package com.xingyun.training.product.domain.service;

import com.xingyun.training.product.domain.aggregate.category.root.Category;

import java.util.List;
import java.util.Map;

/**
 * <p> @description 类目领域规则（防成环、同级重名）。
 *
 * @author : 训练项目组
 * @date : 2026-12-16
 **/
public final class CategoryDomainService {

    private CategoryDomainService() {
    }

    /** 修改父类目防成环：沿 parentId 向上追溯，遇自身/重复抛 CATEGORY_CYCLE(4003)，父节点缺失抛 CATEGORY_NOT_FOUND(4001)。 */
    public static void checkNoCycle(Long targetId, Long newParentId, Map<Long, Category> nodeMap) {
        throw new UnsupportedOperationException("TODO: W2 步骤⑨实现防成环校验");
    }

    /** 同级重名校验：同 parentId 下 name 已存在（排除 excludeId）抛 CATEGORY_NAME_EXISTS(4002)。 */
    public static void assertSiblingNameUnique(List<Category> siblings, String name, Long excludeId) {
        throw new UnsupportedOperationException("TODO: W2 步骤⑨实现同级重名校验");
    }
}
