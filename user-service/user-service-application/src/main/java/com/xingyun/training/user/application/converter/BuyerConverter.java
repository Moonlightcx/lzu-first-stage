package com.xingyun.training.user.application.converter;

import com.xingyun.training.user.client.response.BuyerResponse;
import com.xingyun.training.user.common.dto.BuyerDTO;
import com.xingyun.training.user.common.util.MaskUtil;
import com.xingyun.training.user.domain.model.buyer.Buyer;

/**
 * <p> @description 买家对象转换器：Domain -> DTO/VO。
 *
 * @author : 训练项目组
 * @date : 2026-11-28
 **/
public final class BuyerConverter {

    private BuyerConverter() {
    }

    /**
     * Domain -> Response；手机号脱敏。
     */
    public static BuyerResponse toResponse(Buyer buyer) {
        BuyerResponse response = new BuyerResponse();
        response.setBuyerId(buyer.getId());
        response.setAccountId(buyer.getAccountId());
        response.setName(buyer.getName());
        response.setPhone(MaskUtil.maskPhone(buyer.getPhone()));
        response.setStatus(buyer.getStatus() == null ? null : buyer.getStatus().getCode());
        response.setCooperationStatus(buyer.getCooperationStatus());
        return response;
    }

    public static BuyerDTO toDTO(Buyer buyer) {
        BuyerDTO dto = new BuyerDTO();
        dto.setBuyerId(buyer.getId());
        dto.setAccountId(buyer.getAccountId());
        dto.setName(buyer.getName());
        dto.setPhone(MaskUtil.maskPhone(buyer.getPhone()));
        dto.setStatus(buyer.getStatus() == null ? null : buyer.getStatus().getCode());
        dto.setCooperationStatus(buyer.getCooperationStatus());
        return dto;
    }
}
