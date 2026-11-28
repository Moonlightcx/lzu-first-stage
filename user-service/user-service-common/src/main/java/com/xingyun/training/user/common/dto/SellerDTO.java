package com.xingyun.training.user.common.dto;

import lombok.Data;

/**
 * <p> @description DTO。
 *
 * @author : 训练项目组
 * @date : 2026-11-28
 **/
@Data
public class SellerDTO {
    private Long sellerId;
    private Long accountId;
    private String name;
    private String phone;
    private String shopName;
    private Integer status;
}
