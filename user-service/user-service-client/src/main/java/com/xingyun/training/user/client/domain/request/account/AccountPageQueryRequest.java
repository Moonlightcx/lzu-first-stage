package com.xingyun.training.user.client.domain.request.account;

import com.xingyun.training.user.common.domain.constants.PageConstants;

import lombok.Data;

/**
 * <p> @description 账号分页查询请求。
 *
 * @author : 训练项目组
 * @date : 2026-11-29
 **/
@Data
public class AccountPageQueryRequest {
    /** 页码，从 1 开始 */
    private int page = PageConstants.DEFAULT_PAGE;
    /** 每页条数 */
    private int size = PageConstants.DEFAULT_SIZE;
    /** 账号/名称模糊关键字 */
    private String keyword;
    /** 状态过滤 */
    private Integer status;
}
