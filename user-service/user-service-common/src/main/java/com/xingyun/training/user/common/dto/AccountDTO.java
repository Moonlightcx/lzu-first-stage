package com.xingyun.training.user.common.dto;

import lombok.Data;

/**
 * <p> @description DTO。
 *
 * @author : 训练项目组
 * @date : 2026-11-28
 **/
@Data
public class AccountDTO {
    private Long accountId;
    private String account;
    private String name;
    private String phone;
    private Integer status;
    private String role;
}
