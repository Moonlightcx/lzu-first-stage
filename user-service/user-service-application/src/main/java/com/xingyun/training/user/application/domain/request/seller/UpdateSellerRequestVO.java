package com.xingyun.training.user.application.domain.request.seller;

import lombok.Data;

/** 修改卖家请求 VO。 */
@Data
public class UpdateSellerRequestVO {
    /** 名称 */
    private String name;
    /** 手机号 */
    private String phone;
    /** 店铺名 */
    private String shopName;
}
