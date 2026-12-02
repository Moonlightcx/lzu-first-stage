package com.xingyun.training.user.application.domain.request.seller;

import lombok.Data;

/**
 * <p> @description 修改卖家请求 VO。
 *
 * @author : 训练项目组
 * @date : 2026-11-29
 **/
@Data
public class UpdateSellerRequestVO {
    /** 名称 */
    private String name;
    /** 手机号 */
    private String phone;
    /** 店铺名 */
    private String shopName;
}
