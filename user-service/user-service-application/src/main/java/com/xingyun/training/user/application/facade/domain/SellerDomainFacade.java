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

    /** 创建并持久化卖家聚合。 */
    Seller create(Seller seller);

    /** 按卖家 id 查询卖家聚合并回填账号信息。 */
    Seller getById(Long id);

    /** 按账号 id 查询卖家聚合并回填账号信息。 */
    Seller getByAccountId(Long accountId);

    /** 局部更新卖家资料。 */
    void update(Long id, Consumer<Seller> consumer);

    /** 修改卖家启用状态。 */
    void updateStatus(Long id, UserStatusEnum status);

    /** 分页查询卖家列表并批量回填账号信息。 */
    PageResult<Seller> page(int page, int size, String keyword, Integer status);
}
