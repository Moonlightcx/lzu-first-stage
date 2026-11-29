package com.xingyun.training.user.infrastructure.db.repository;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.xingyun.training.user.common.domain.dto.PageResult;
import com.xingyun.training.user.common.enums.account.UserStatusEnum;
import com.xingyun.training.user.domain.aggregate.account.root.Account;
import com.xingyun.training.user.domain.aggregate.account.repository.AccountRepository;
import com.xingyun.training.user.infrastructure.db.converter.AccountPOConverter;
import com.xingyun.training.user.infrastructure.db.entity.AccountPO;
import com.xingyun.training.user.infrastructure.db.mapper.AccountMapper;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * <p> @description 仓储实现。
 *
 * @author : 训练项目组
 * @date : 2026-11-28
 **/
@Repository
public class AccountRepositoryImpl implements AccountRepository {

    private final AccountMapper accountMapper;
    private final AccountPOConverter accountPOConverter;

    public AccountRepositoryImpl(AccountMapper accountMapper, AccountPOConverter accountPOConverter) {
        this.accountMapper = accountMapper;
        this.accountPOConverter = accountPOConverter;
    }

    /**
     * 登录/注册校验用：按 account 唯一键查询。
     */
    @Override
    public Optional<Account> findByAccount(String account) {
        AccountPO po = accountMapper.selectOne(new LambdaQueryWrapper<AccountPO>()
                .eq(AccountPO::getAccount, account));
        return Optional.ofNullable(po).map(accountPOConverter::toDomain);
    }

    /** 按 id 查询。 */
    @Override
    public Optional<Account> findById(Long id) {
        return Optional.ofNullable(accountMapper.selectById(id)).map(accountPOConverter::toDomain);
    }

    /**
     * 分页：account/name 模糊查询，status 精确过滤。
     */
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
        List<Account> list = result.getRecords().stream().map(accountPOConverter::toDomain).toList();
        return PageResult.of(list, result.getTotal(), page, size);
    }

    /**
     * 新增/更新账号；新增时补创建时间、更新时间和版本号。
     */
    @Override
    public Account save(Account account) {
        AccountPO po = accountPOConverter.toPO(account);
        long now = System.currentTimeMillis();
        if (po.getId() == null) {
            po.setCreatedAt(now);
            po.setUpdatedAt(now);
            po.setVersion(0);
            accountMapper.insert(po);
            account.setId(po.getId());
            account.getAccountInfo().setAccountId(po.getId());
        } else {
            po.setUpdatedAt(now);
            accountMapper.updateById(po);
        }
        account.setCreatedAt(po.getCreatedAt());
        account.setUpdatedAt(po.getUpdatedAt());
        account.setVersion(po.getVersion());
        return account;
    }

    /**
     * 只更新 status 字段，避免整对象覆盖。
     */
    @Override
    public void updateStatus(Long id, UserStatusEnum status) {
        AccountPO po = new AccountPO();
        po.setId(id);
        po.setStatus(status.getCode());
        po.setUpdatedAt(System.currentTimeMillis());
        accountMapper.updateById(po);
    }

    /**
     * 只更新 password_hash 字段。
     */
    @Override
    public void updatePassword(Long id, String passwordHash) {
        AccountPO po = new AccountPO();
        po.setId(id);
        po.setPasswordHash(passwordHash);
        po.setUpdatedAt(System.currentTimeMillis());
        accountMapper.updateById(po);
    }

    /** existsByAccount。 */
    @Override
    public boolean existsByAccount(String account) {
        return accountMapper.selectCount(new LambdaQueryWrapper<AccountPO>()
                .eq(AccountPO::getAccount, account)) > 0;
    }
}
