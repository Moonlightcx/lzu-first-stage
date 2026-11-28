package com.xingyun.training.user.client.request;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

/**
 * <p> @description 请求参数。
 *
 * @author : 训练项目组
 * @date : 2026-11-28
 **/
@Data
public class UpdateStatusRequest {
    @NotNull(message = "状态不能为空")
    private Integer status;
}
