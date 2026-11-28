package com.xingyun.training.user.infrastructure.db.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.xingyun.training.user.infrastructure.db.entity.BuyerPO;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface BuyerMapper extends BaseMapper<BuyerPO> {
}
