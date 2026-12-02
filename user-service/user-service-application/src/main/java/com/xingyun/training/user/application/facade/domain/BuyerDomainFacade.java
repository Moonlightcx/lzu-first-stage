package com.xingyun.training.user.application.facade.domain;

import com.xingyun.training.user.common.domain.dto.PageResult;
import com.xingyun.training.user.common.enums.account.UserStatusEnum;
import com.xingyun.training.user.domain.aggregate.buyer.root.Buyer;

import java.util.function.Consumer;

/**
 * <p> @description 领域门面，编排领域能力。
 *
 * @author : 训练项目组
 * @date : 2026-11-28
 **/
public interface BuyerDomainFacade {

    /** 创建并持久化买家聚合。 */
    Buyer create(Buyer buyer);

    /** 按买家 id 查询买家聚合并回填账号信息。 */
    Buyer getById(Long id);

    /** 按账号 id 查询买家聚合并回填账号信息。 */
    Buyer getByAccountId(Long accountId);

    /** 局部更新买家资料。 */
    void update(Long id, Consumer<Buyer> consumer);

    /** 修改买家启用状态。 */
    void updateStatus(Long id, UserStatusEnum status);

    /** 分页查询买家列表并批量回填账号信息。 */
    PageResult<Buyer> page(int page, int size, String keyword, Integer status);
}
