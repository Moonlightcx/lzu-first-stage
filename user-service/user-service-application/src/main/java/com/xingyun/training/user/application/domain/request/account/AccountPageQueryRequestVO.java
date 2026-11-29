package com.xingyun.training.user.application.domain.request.account;

import lombok.Data;

/** 账号分页查询 VO。 */
@Data
public class AccountPageQueryRequestVO {
    /** 页码 */
    private int page = 1;
    /** 每页条数 */
    private int size = 10;
    /** 模糊关键字 */
    private String keyword;
    /** 状态 */
    private Integer status;
}
