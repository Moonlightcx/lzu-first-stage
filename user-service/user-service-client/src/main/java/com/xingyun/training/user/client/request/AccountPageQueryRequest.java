package com.xingyun.training.user.client.request;

import lombok.Data;

@Data
public class AccountPageQueryRequest {
    private int page = 1;
    private int size = 10;
    private String keyword;
    private Integer status;
}
