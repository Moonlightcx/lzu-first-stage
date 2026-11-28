package com.xingyun.training.user.application.domain;

import com.xingyun.training.user.common.api.PageResult;
import com.xingyun.training.user.common.model.UserStatus;
import com.xingyun.training.user.domain.model.seller.Seller;

import java.util.function.Consumer;

public interface SellerDomainFacade {

    Seller create(Seller seller);

    Seller getById(Long id);

    Seller getByAccountId(Long accountId);

    void update(Long id, Consumer<Seller> consumer);

    void updateStatus(Long id, UserStatus status);

    PageResult<Seller> page(int page, int size, String keyword, Integer status);
}
