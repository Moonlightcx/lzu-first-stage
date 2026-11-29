package com.xingyun.training.user.domain.aggregate.buyer.repository;

import com.xingyun.training.user.common.domain.dto.PageResult;
import com.xingyun.training.user.common.enums.account.UserStatusEnum;
import com.xingyun.training.user.domain.aggregate.buyer.root.Buyer;

import java.util.Optional;
import java.util.function.Consumer;

/**
 * <p> @description 买家仓储接口：按聚合读写。
 *
 * @author : 训练项目组
 * @date : 2026-11-28
 **/
public interface BuyerRepository {
    /** 按 id 查询。 */

    Optional<Buyer> findById(Long id);
    /** 按账号 id 查询。 */

    Optional<Buyer> findByAccountId(Long accountId);
    /** 分页查询。 */

    PageResult<Buyer> page(int page, int size, String keyword, Integer status);
    /** 保存。 */

    Buyer save(Buyer buyer);
    /** 修改资料。 */

    void update(Long id, Consumer<Buyer> consumer);
    /** 修改状态。 */

    void updateStatus(Long id, UserStatusEnum status);
}
