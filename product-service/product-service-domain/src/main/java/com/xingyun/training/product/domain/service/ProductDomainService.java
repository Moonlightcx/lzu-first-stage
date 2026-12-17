package com.xingyun.training.product.domain.service;

import com.xingyun.training.product.domain.aggregate.attribute.root.AttributeTemplate;
import com.xingyun.training.product.domain.aggregate.category.root.Category;
import com.xingyun.training.product.domain.aggregate.product.root.Product;

import java.util.List;

/**
 * <p> @description 商品领域规则（发布校验、上架复检）。
 *
 * @author : 训练项目组
 * @date : 2026-12-16
 **/
public final class ProductDomainService {

    private ProductDomainService() {
    }

    /** 发布校验：类目启用、必填属性齐全(4004)、至少 1 SKU、价格 Long 分、库存非负。 */
    public static void validatePublish(Product product, Category category, List<AttributeTemplate> templates) {
        throw new UnsupportedOperationException("TODO: W2 步骤⑨实现发布校验");
    }

    /** 上架复检：类目启用、必填属性齐全、至少 1 个启用且库存非负的 SKU。 */
    public static void validateOnShelf(Product product, Category category, List<AttributeTemplate> templates) {
        throw new UnsupportedOperationException("TODO: W2 步骤⑨实现上架复检");
    }
}
