package com.xingyun.training.user.application.domain.request.seller;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

/** 卖家启停请求 VO。 */
@Data
public class UpdateSellerStatusRequestVO {
    @NotNull(message = "状态不能为空")
    /** 状态 */
    private Integer status;
}
