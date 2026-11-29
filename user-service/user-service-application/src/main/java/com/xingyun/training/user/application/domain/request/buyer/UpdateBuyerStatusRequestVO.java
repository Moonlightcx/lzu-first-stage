package com.xingyun.training.user.application.domain.request.buyer;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

/** 买家启停请求 VO。 */
@Data
public class UpdateBuyerStatusRequestVO {
    @NotNull(message = "状态不能为空")
    /** 状态 */
    private Integer status;
}
