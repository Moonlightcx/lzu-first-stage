package com.xingyun.training.user.client.response;

import lombok.Data;

/**
 * <p> @description 响应结果。
 *
 * @author : 训练项目组
 * @date : 2026-11-28
 **/
@Data
public class SellerResponse {
    private Long sellerId;
    private Long accountId;
    private String name;
    private String phone;
    private String shopName;
    private Integer status;
}
