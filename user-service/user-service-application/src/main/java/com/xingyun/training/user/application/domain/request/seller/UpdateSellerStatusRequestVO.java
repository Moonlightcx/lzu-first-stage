package com.xingyun.training.user.application.domain.request.seller;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

/**
 * <p> @description 卖家启停请求 VO。
 *
 * @author : 训练项目组
 * @date : 2026-11-29
 **/
@Data
public class UpdateSellerStatusRequestVO {
    /** 状态 */
    @NotNull(message = "状态不能为空")
    private Integer status;
}
