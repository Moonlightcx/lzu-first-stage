package com.xingyun.training.user.application.domain.request.buyer;

import lombok.Data;

/**
 * <p> @description 修改买家请求 VO。
 *
 * @author : 训练项目组
 * @date : 2026-11-29
 **/
@Data
public class UpdateBuyerRequestVO {
    /** 名称 */
    private String name;
    /** 手机号 */
    private String phone;
    /** 合作状态 */
    private Integer cooperationStatus;
}
