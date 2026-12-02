package com.xingyun.training.user.application.facade.query;

import com.xingyun.training.user.client.domain.response.account.AccountResponse;
import com.xingyun.training.user.common.domain.dto.PageResult;

/**
 * <p> @description 读操作门面。
 *
 * @author : 训练项目组
 * @date : 2026-11-28
 **/
public interface AccountQueryFacade {

    /** 按账号 id 查询账号详情。 */
    AccountResponse detail(Long accountId);

    /** 分页查询账号列表。 */
    PageResult<AccountResponse> page(int page, int size, String keyword, Integer status);
}
