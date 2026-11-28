package com.xingyun.training.user.application.query;

import com.xingyun.training.user.client.response.AccountResponse;
import com.xingyun.training.user.common.api.PageResult;

public interface AccountQueryFacade {
    AccountResponse me();

    AccountResponse detail(Long accountId);

    PageResult<AccountResponse> page(int page, int size, String keyword, Integer status);
}
