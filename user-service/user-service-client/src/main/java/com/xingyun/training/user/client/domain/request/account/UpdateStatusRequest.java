package com.xingyun.training.user.client.domain.request.account;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

/**
 * <p> @description 启停请求。
 *
 * @author : 训练项目组
 * @date : 2026-11-29
 **/
@Data
public class UpdateStatusRequest {
    /** 1 启用，0 禁用 */
    @NotNull(message = "状态不能为空")
    private Integer status;
}
