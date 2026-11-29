package com.xingyun.training.user.application.facade.query.impl;

import com.xingyun.training.user.application.converter.AccountConverter;
import com.xingyun.training.user.application.facade.domain.AccountDomainFacade;
import com.xingyun.training.user.application.facade.query.AccountQueryFacade;
import com.xingyun.training.user.application.config.UserContext;
import com.xingyun.training.user.client.domain.response.account.AccountResponse;
import com.xingyun.training.user.common.exception.UserServiceErrorCode;
import com.xingyun.training.user.common.domain.dto.PageResult;
import com.xingyun.training.user.common.exception.BizException;
import com.xingyun.training.user.domain.aggregate.account.valueobject.LoginUser;
import com.xingyun.training.user.domain.aggregate.account.root.Account;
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
    private final AccountConverter accountConverter;

    public AccountQueryFacadeImpl(AccountDomainFacade accountDomainFacade,
                                  AccountConverter accountConverter) {
        this.accountDomainFacade = accountDomainFacade;
        this.accountConverter = accountConverter;
    }

    /** 查询当前用户。 */
    @Override
    public AccountResponse me() {
        LoginUser loginUser = UserContext.get();
        if (loginUser == null) {
            throw new BizException(UserServiceErrorCode.UNAUTHORIZED);
        }
        return accountConverter.toResponse(accountDomainFacade.getById(loginUser.getAccountId()));
    }

    /** 查询详情。 */
    @Override
    public AccountResponse detail(Long accountId) {
        // TODO 第一周作业：参考 me()，调用 getById + Converter
        throw new UnsupportedOperationException("TODO: 第一周作业 - 实现账号详情");
    }

    /** 分页查询。 */
    @Override
    public PageResult<AccountResponse> page(int page, int size, String keyword, Integer status) {
        // TODO 第一周作业：参考 BuyerQueryFacadeImpl.page
        throw new UnsupportedOperationException("TODO: 第一周作业 - 实现账号分页");
    }
}
