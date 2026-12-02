package com.xingyun.training.user.application.domain.response.seller;

import lombok.Data;

/**
 * <p> @description 卖家响应 VO。
 *
 * @author : 训练项目组
 * @date : 2026-11-29
 **/
@Data
public class SellerResponseVO {
    /** 卖家 id */
    private Long sellerId;
    /** 账号 id */
    private Long accountId;
    /** 名称 */
    private String name;
    /** 手机号 */
    private String phone;
    /** 店铺名 */
    private String shopName;
    /** 状态 */
    private Integer status;
}
