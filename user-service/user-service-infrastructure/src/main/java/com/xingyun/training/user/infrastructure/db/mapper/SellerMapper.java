package com.xingyun.training.user.infrastructure.db.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.xingyun.training.user.infrastructure.db.entity.SellerPO;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface SellerMapper extends BaseMapper<SellerPO> {
}
