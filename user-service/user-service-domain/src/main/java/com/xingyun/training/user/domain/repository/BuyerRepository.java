package com.xingyun.training.user.domain.repository;

import com.xingyun.training.user.common.api.PageResult;
import com.xingyun.training.user.common.model.UserStatus;
import com.xingyun.training.user.domain.model.buyer.Buyer;

import java.util.Optional;
import java.util.function.Consumer;

public interface BuyerRepository {

    Optional<Buyer> findById(Long id);

    Optional<Buyer> findByAccountId(Long accountId);

    PageResult<Buyer> page(int page, int size, String keyword, Integer status);

    Buyer save(Buyer buyer);

    void update(Long id, Consumer<Buyer> consumer);

    void updateStatus(Long id, UserStatus status);
}
