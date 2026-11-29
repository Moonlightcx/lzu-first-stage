package com.xingyun.training.user.infrastructure.db.repository;

import com.xingyun.training.user.common.domain.dto.PageResult;
import com.xingyun.training.user.common.enums.account.UserStatusEnum;
import com.xingyun.training.user.domain.aggregate.seller.root.Seller;
import com.xingyun.training.user.domain.aggregate.seller.repository.SellerRepository;
import com.xingyun.training.user.infrastructure.db.mapper.SellerMapper;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.function.Consumer;

/**
 * <p> @description 仓储实现。
 *
 * @author : 训练项目组
 * @date : 2026-11-28
 **/
@Repository
public class SellerRepositoryImpl implements SellerRepository {

    private final SellerMapper sellerMapper;

    public SellerRepositoryImpl(SellerMapper sellerMapper) {
        this.sellerMapper = sellerMapper;
    }

    /** 按 id 查询。 */
    @Override
    public Optional<Seller> findById(Long id) {
        // TODO 第一周作业：参考 BuyerRepositoryImpl.findById
        throw new UnsupportedOperationException("TODO: 第一周作业 - 实现 SellerRepository.findById");
    }

    /** 按账号 id 查询。 */
    @Override
    public Optional<Seller> findByAccountId(Long accountId) {
        // TODO 第一周作业：参考 BuyerRepositoryImpl.findByAccountId
        throw new UnsupportedOperationException("TODO: 第一周作业 - 实现 SellerRepository.findByAccountId");
    }

    /** 分页查询。 */
    @Override
    public PageResult<Seller> page(int page, int size, String keyword, Integer status) {
        // TODO 第一周作业：参考 BuyerRepositoryImpl.page
        throw new UnsupportedOperationException("TODO: 第一周作业 - 实现 SellerRepository.page");
    }

    /** 保存。 */
    @Override
    public Seller save(Seller seller) {
        // TODO 第一周作业：参考 BuyerRepositoryImpl.save
        throw new UnsupportedOperationException("TODO: 第一周作业 - 实现 SellerRepository.save");
    }

    /** 修改资料。 */
    @Override
    public void update(Long id, Consumer<Seller> consumer) {
        // TODO 第一周作业：参考 BuyerRepositoryImpl.update
        throw new UnsupportedOperationException("TODO: 第一周作业 - 实现 SellerRepository.update");
    }

    /** 修改状态。 */
    @Override
    public void updateStatus(Long id, UserStatusEnum status) {
        // TODO 第一周作业：参考 BuyerRepositoryImpl.updateStatus
        throw new UnsupportedOperationException("TODO: 第一周作业 - 实现 SellerRepository.updateStatus");
    }
}
