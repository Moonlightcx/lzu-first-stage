package com.xingyun.training.user.application.domain.request.account;

import com.xingyun.training.user.common.domain.constants.PageConstants;

import lombok.Data;

/** 账号分页查询 VO。 */
@Data
public class AccountPageQueryRequestVO {
    /** 页码 */
    private int page = PageConstants.DEFAULT_PAGE;
    /** 每页条数 */
    private int size = PageConstants.DEFAULT_SIZE;
    /** 模糊关键字 */
    private String keyword;
    /** 状态 */
    private Integer status;
}
