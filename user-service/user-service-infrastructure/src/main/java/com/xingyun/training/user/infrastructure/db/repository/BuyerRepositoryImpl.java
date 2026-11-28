package com.xingyun.training.user.infrastructure.db.repository;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.xingyun.training.user.common.api.ErrorCode;
import com.xingyun.training.user.common.api.PageResult;
import com.xingyun.training.user.common.exception.BizException;
import com.xingyun.training.user.common.model.UserStatus;
import com.xingyun.training.user.domain.model.buyer.Buyer;
import com.xingyun.training.user.domain.repository.BuyerRepository;
import com.xingyun.training.user.infrastructure.db.converter.BuyerPOConverter;
import com.xingyun.training.user.infrastructure.db.entity.BuyerPO;
import com.xingyun.training.user.infrastructure.db.mapper.BuyerMapper;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.function.Consumer;

@Repository
public class BuyerRepositoryImpl implements BuyerRepository {

    private final BuyerMapper buyerMapper;

    public BuyerRepositoryImpl(BuyerMapper buyerMapper) {
        this.buyerMapper = buyerMapper;
    }

    @Override
    public Optional<Buyer> findById(Long id) {
        return Optional.ofNullable(buyerMapper.selectById(id)).map(BuyerPOConverter::toDomain);
    }

    @Override
    public Optional<Buyer> findByAccountId(Long accountId) {
        BuyerPO po = buyerMapper.selectOne(new LambdaQueryWrapper<BuyerPO>()
                .eq(BuyerPO::getAccountId, accountId));
        return Optional.ofNullable(po).map(BuyerPOConverter::toDomain);
    }

    @Override
    public PageResult<Buyer> page(int page, int size, String keyword, Integer status) {
        LambdaQueryWrapper<BuyerPO> wrapper = new LambdaQueryWrapper<>();
        if (keyword != null && !keyword.isBlank()) {
            wrapper.and(w -> w.like(BuyerPO::getName, keyword).or().like(BuyerPO::getPhone, keyword));
        }
        if (status != null) {
            wrapper.eq(BuyerPO::getStatus, status);
        }
        wrapper.orderByDesc(BuyerPO::getId);
        Page<BuyerPO> result = buyerMapper.selectPage(new Page<>(page, size), wrapper);
        List<Buyer> list = result.getRecords().stream().map(BuyerPOConverter::toDomain).toList();
        return PageResult.of(list, result.getTotal(), page, size);
    }

    @Override
    public Buyer save(Buyer buyer) {
        BuyerPO po = BuyerPOConverter.toPO(buyer);
        long now = System.currentTimeMillis();
        if (po.getId() == null) {
            po.setCreatedAt(now);
            po.setUpdatedAt(now);
            po.setVersion(0);
            buyerMapper.insert(po);
            buyer.setId(po.getId());
        } else {
            po.setUpdatedAt(now);
            buyerMapper.updateById(po);
        }
        buyer.setCreatedAt(po.getCreatedAt());
        buyer.setUpdatedAt(po.getUpdatedAt());
        buyer.setVersion(po.getVersion());
        return buyer;
    }

    @Override
    public void update(Long id, Consumer<Buyer> consumer) {
        Buyer buyer = findById(id).orElseThrow(() -> new BizException(ErrorCode.BUYER_NOT_FOUND));
        consumer.accept(buyer);
        BuyerPO po = BuyerPOConverter.toPO(buyer);
        po.setId(id);
        po.setUpdatedAt(System.currentTimeMillis());
        buyerMapper.updateById(po);
    }

    @Override
    public void updateStatus(Long id, UserStatus status) {
        BuyerPO po = new BuyerPO();
        po.setId(id);
        po.setStatus(status.getCode());
        po.setUpdatedAt(System.currentTimeMillis());
        buyerMapper.updateById(po);
    }
}
