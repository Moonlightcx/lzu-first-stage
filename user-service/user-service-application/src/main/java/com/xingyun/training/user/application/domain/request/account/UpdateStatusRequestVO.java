package com.xingyun.training.user.application.domain.request.account;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

/** 启停请求 VO。 */
@Data
public class UpdateStatusRequestVO {
    @NotNull(message = "状态不能为空")
    /** 状态 */
    private Integer status;
}
