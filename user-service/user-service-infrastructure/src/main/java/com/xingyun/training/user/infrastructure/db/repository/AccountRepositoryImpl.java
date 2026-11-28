package com.xingyun.training.user.infrastructure.db.repository;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.xingyun.training.user.common.api.PageResult;
import com.xingyun.training.user.common.model.UserStatus;
import com.xingyun.training.user.domain.model.account.Account;
import com.xingyun.training.user.domain.repository.AccountRepository;
import com.xingyun.training.user.infrastructure.db.converter.AccountPOConverter;
import com.xingyun.training.user.infrastructure.db.entity.AccountPO;
import com.xingyun.training.user.infrastructure.db.mapper.AccountMapper;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class AccountRepositoryImpl implements AccountRepository {

    private final AccountMapper accountMapper;

    public AccountRepositoryImpl(AccountMapper accountMapper) {
        this.accountMapper = accountMapper;
    }

    @Override
    public Optional<Account> findByAccount(String account) {
        AccountPO po = accountMapper.selectOne(new LambdaQueryWrapper<AccountPO>()
                .eq(AccountPO::getAccount, account));
        return Optional.ofNullable(po).map(AccountPOConverter::toDomain);
    }

    @Override
    public Optional<Account> findById(Long id) {
        return Optional.ofNullable(accountMapper.selectById(id)).map(AccountPOConverter::toDomain);
    }

    @Override
    public PageResult<Account> page(int page, int size, String keyword, Integer status) {
        LambdaQueryWrapper<AccountPO> wrapper = new LambdaQueryWrapper<>();
        if (keyword != null && !keyword.isBlank()) {
            wrapper.and(w -> w.like(AccountPO::getAccount, keyword).or().like(AccountPO::getName, keyword));
        }
        if (status != null) {
            wrapper.eq(AccountPO::getStatus, status);
        }
        wrapper.orderByDesc(AccountPO::getId);
        Page<AccountPO> result = accountMapper.selectPage(new Page<>(page, size), wrapper);
        List<Account> list = result.getRecords().stream().map(AccountPOConverter::toDomain).toList();
        return PageResult.of(list, result.getTotal(), page, size);
    }

    @Override
    public Account save(Account account) {
        AccountPO po = AccountPOConverter.toPO(account);
        long now = System.currentTimeMillis();
        if (po.getId() == null) {
            po.setCreatedAt(now);
            po.setUpdatedAt(now);
            po.setVersion(0);
            accountMapper.insert(po);
            account.setId(po.getId());
        } else {
            po.setUpdatedAt(now);
            accountMapper.updateById(po);
        }
        account.setCreatedAt(po.getCreatedAt());
        account.setUpdatedAt(po.getUpdatedAt());
        account.setVersion(po.getVersion());
        return account;
    }

    @Override
    public void updateStatus(Long id, UserStatus status) {
        AccountPO po = new AccountPO();
        po.setId(id);
        po.setStatus(status.getCode());
        po.setUpdatedAt(System.currentTimeMillis());
        accountMapper.updateById(po);
    }

    @Override
    public boolean existsByAccount(String account) {
        return accountMapper.selectCount(new LambdaQueryWrapper<AccountPO>()
                .eq(AccountPO::getAccount, account)) > 0;
    }
}
