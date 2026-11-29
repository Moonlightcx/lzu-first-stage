package com.xingyun.training.user.application.domain.response.buyer;

import lombok.Data;

/** 买家响应 VO。 */
@Data
public class BuyerResponseVO {
    /** 买家 id */
    private Long buyerId;
    /** 账号 id */
    private Long accountId;
    /** 名称 */
    private String name;
    /** 手机号 */
    private String phone;
    /** 状态 */
    private Integer status;
    /** 合作状态 */
    private Integer cooperationStatus;
}
