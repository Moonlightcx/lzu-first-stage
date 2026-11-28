package com.xingyun.training.user.application.converter;

import com.xingyun.training.user.client.response.SellerResponse;
import com.xingyun.training.user.common.dto.SellerDTO;
import com.xingyun.training.user.common.util.MaskUtil;
import com.xingyun.training.user.domain.model.seller.Seller;

/**
 * <p> @description 卖家对象转换器：Domain -> DTO/VO。
 *
 * @author : 训练项目组
 * @date : 2026-11-28
 **/
public final class SellerConverter {

    private SellerConverter() {
    }

    public static SellerResponse toResponse(Seller seller) {
        SellerResponse response = new SellerResponse();
        response.setSellerId(seller.getId());
        response.setAccountId(seller.getAccountId());
        response.setName(seller.getName());
        response.setPhone(MaskUtil.maskPhone(seller.getPhone()));
        response.setShopName(seller.getShopName());
        response.setStatus(seller.getStatus() == null ? null : seller.getStatus().getCode());
        return response;
    }

    public static SellerDTO toDTO(Seller seller) {
        SellerDTO dto = new SellerDTO();
        dto.setSellerId(seller.getId());
        dto.setAccountId(seller.getAccountId());
        dto.setName(seller.getName());
        dto.setPhone(MaskUtil.maskPhone(seller.getPhone()));
        dto.setShopName(seller.getShopName());
        dto.setStatus(seller.getStatus() == null ? null : seller.getStatus().getCode());
        return dto;
    }
}
