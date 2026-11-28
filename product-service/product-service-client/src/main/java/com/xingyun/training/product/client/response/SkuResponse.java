package com.xingyun.training.product.client.response;

import lombok.Data;

/**
 * <p> @description 响应结果。
 *
 * @author : 训练项目组
 * @date : 2026-11-28
 **/
@Data
public class SkuResponse {
    private Long id;
    private Long productId;
    private String spec;
    private Long price;
    private Integer stock;
    private Integer status;
}
