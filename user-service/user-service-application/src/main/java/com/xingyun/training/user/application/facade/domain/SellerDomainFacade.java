package com.xingyun.training.user.application.facade.domain;

import com.xingyun.training.user.common.domain.dto.PageResult;
import com.xingyun.training.user.common.enums.account.UserStatusEnum;
import com.xingyun.training.user.domain.aggregate.seller.root.Seller;

import java.util.function.Consumer;

/**
 * <p> @description 领域门面，编排领域能力。
 *
 * @author : 训练项目组
 * @date : 2026-11-28
 **/
public interface SellerDomainFacade {
    /** 创建。 */

    Seller create(Seller seller);
    /** 按 id 查询。 */

    Seller getById(Long id);
    /** 按账号 id 查询。 */

    Seller getByAccountId(Long accountId);
    /** 修改资料。 */

    void update(Long id, Consumer<Seller> consumer);
    /** 修改状态。 */

    void updateStatus(Long id, UserStatusEnum status);
    /** 分页查询。 */

    PageResult<Seller> page(int page, int size, String keyword, Integer status);
}
