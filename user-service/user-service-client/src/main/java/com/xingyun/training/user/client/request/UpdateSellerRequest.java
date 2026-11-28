package com.xingyun.training.user.client.request;

import lombok.Data;

/**
 * <p> @description 请求参数。
 *
 * @author : 训练项目组
 * @date : 2026-11-28
 **/
@Data
public class UpdateSellerRequest {
    private String name;
    private String phone;
    private String shopName;
}
