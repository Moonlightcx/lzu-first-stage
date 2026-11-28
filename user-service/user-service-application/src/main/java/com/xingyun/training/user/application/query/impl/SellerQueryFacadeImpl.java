package com.xingyun.training.user.application.query.impl;

import com.xingyun.training.user.application.query.SellerQueryFacade;
import com.xingyun.training.user.client.response.SellerResponse;
import com.xingyun.training.user.common.api.PageResult;
import org.springframework.stereotype.Service;

/**
 * <p> @description 读操作门面。
 *
 * @author : 训练项目组
 * @date : 2026-11-28
 **/
@Service
public class SellerQueryFacadeImpl implements SellerQueryFacade {

    @Override
    public SellerResponse me() {
        // TODO 第一周作业：参考 BuyerQueryFacadeImpl.me
        throw new UnsupportedOperationException("TODO: 第一周作业 - 实现卖家当前用户查询");
    }

    @Override
    public SellerResponse detail(Long sellerId) {
        // TODO 第一周作业：参考 BuyerQueryFacadeImpl.detail
        throw new UnsupportedOperationException("TODO: 第一周作业 - 实现卖家详情");
    }

    @Override
    public PageResult<SellerResponse> page(int page, int size, String keyword, Integer status) {
        // TODO 第一周作业：参考 BuyerQueryFacadeImpl.page
        throw new UnsupportedOperationException("TODO: 第一周作业 - 实现卖家分页");
    }
}
