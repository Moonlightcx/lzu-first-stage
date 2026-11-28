package com.xingyun.training.user.client.request;

import lombok.Data;

/**
 * <p> @description 请求参数。
 *
 * @author : 训练项目组
 * @date : 2026-11-28
 **/
@Data
public class AccountPageQueryRequest {
    private int page = 1;
    private int size = 10;
    private String keyword;
    private Integer status;
}
