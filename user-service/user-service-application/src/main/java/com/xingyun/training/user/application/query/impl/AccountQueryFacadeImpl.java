package com.xingyun.training.user.application.query.impl;

import com.xingyun.training.user.application.converter.AccountConverter;
import com.xingyun.training.user.application.domain.AccountDomainFacade;
import com.xingyun.training.user.application.query.AccountQueryFacade;
import com.xingyun.training.user.application.security.UserContext;
import com.xingyun.training.user.client.response.AccountResponse;
import com.xingyun.training.user.common.api.ErrorCode;
import com.xingyun.training.user.common.api.PageResult;
import com.xingyun.training.user.common.exception.BizException;
import com.xingyun.training.user.common.model.LoginUser;
import com.xingyun.training.user.domain.model.account.Account;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * <p> @description 读操作门面。
 *
 * @author : 训练项目组
 * @date : 2026-11-28
 **/
@Service
public class AccountQueryFacadeImpl implements AccountQueryFacade {

    private final AccountDomainFacade accountDomainFacade;

    public AccountQueryFacadeImpl(AccountDomainFacade accountDomainFacade) {
        this.accountDomainFacade = accountDomainFacade;
    }

    @Override
    public AccountResponse me() {
        LoginUser loginUser = UserContext.get();
        if (loginUser == null) {
            throw new BizException(ErrorCode.UNAUTHORIZED);
        }
        return AccountConverter.toResponse(accountDomainFacade.getById(loginUser.getAccountId()));
    }

    @Override
    public AccountResponse detail(Long accountId) {
        // TODO 第一周作业：参考 me()，调用 getById + Converter
        throw new UnsupportedOperationException("TODO: 第一周作业 - 实现账号详情");
    }

    @Override
    public PageResult<AccountResponse> page(int page, int size, String keyword, Integer status) {
        // TODO 第一周作业：参考 BuyerQueryFacadeImpl.page
        throw new UnsupportedOperationException("TODO: 第一周作业 - 实现账号分页");
    }
}
