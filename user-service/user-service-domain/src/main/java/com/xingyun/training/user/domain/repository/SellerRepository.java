package com.xingyun.training.user.domain.repository;

import com.xingyun.training.user.common.api.PageResult;
import com.xingyun.training.user.common.model.UserStatus;
import com.xingyun.training.user.domain.model.seller.Seller;

import java.util.Optional;
import java.util.function.Consumer;

/**
 * <p> @description 卖家仓储接口：按聚合读写。
 *
 * @author : 训练项目组
 * @date : 2026-11-28
 **/
public interface SellerRepository {

    Optional<Seller> findById(Long id);

    Optional<Seller> findByAccountId(Long accountId);

    PageResult<Seller> page(int page, int size, String keyword, Integer status);

    Seller save(Seller seller);

    void update(Long id, Consumer<Seller> consumer);

    void updateStatus(Long id, UserStatus status);
}
