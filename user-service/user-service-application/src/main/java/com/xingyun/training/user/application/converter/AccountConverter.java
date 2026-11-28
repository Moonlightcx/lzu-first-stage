package com.xingyun.training.user.application.converter;

import com.xingyun.training.user.client.response.AccountResponse;
import com.xingyun.training.user.common.dto.AccountDTO;
import com.xingyun.training.user.common.util.MaskUtil;
import com.xingyun.training.user.domain.model.account.Account;

/**
 * <p> @description 账号对象转换器：Domain -> DTO/VO。
 *
 * @author : 训练项目组
 * @date : 2026-11-28
 **/
public final class AccountConverter {

    private AccountConverter() {
    }

    /**
     * Domain -> Response；手机号脱敏，不返回密码。
     */
    public static AccountResponse toResponse(Account account) {
        AccountResponse response = new AccountResponse();
        response.setAccountId(account.getId());
        response.setAccount(account.getAccount());
        response.setName(account.getName());
        response.setPhone(MaskUtil.maskPhone(account.getPhone()));
        response.setStatus(account.getStatus() == null ? null : account.getStatus().getCode());
        response.setRole(account.getRole() == null ? null : account.getRole().name());
        return response;
    }

    public static AccountDTO toDTO(Account account) {
        AccountDTO dto = new AccountDTO();
        dto.setAccountId(account.getId());
        dto.setAccount(account.getAccount());
        dto.setName(account.getName());
        dto.setPhone(MaskUtil.maskPhone(account.getPhone()));
        dto.setStatus(account.getStatus() == null ? null : account.getStatus().getCode());
        dto.setRole(account.getRole() == null ? null : account.getRole().name());
        return dto;
    }
}
