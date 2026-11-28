package com.xingyun.training.user.application.domain;

import com.xingyun.training.user.common.api.PageResult;
import com.xingyun.training.user.common.model.UserStatus;
import com.xingyun.training.user.domain.model.buyer.Buyer;

import java.util.function.Consumer;

/**
 * <p> @description 领域门面，编排领域能力。
 *
 * @author : 训练项目组
 * @date : 2026-11-28
 **/
public interface BuyerDomainFacade {

    Buyer create(Buyer buyer);

    Buyer getById(Long id);

    Buyer getByAccountId(Long accountId);

    void update(Long id, Consumer<Buyer> consumer);

    void updateStatus(Long id, UserStatus status);

    PageResult<Buyer> page(int page, int size, String keyword, Integer status);
}
