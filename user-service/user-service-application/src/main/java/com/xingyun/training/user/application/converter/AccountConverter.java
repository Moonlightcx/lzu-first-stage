package com.xingyun.training.user.application.converter;

import com.xingyun.training.user.client.domain.response.account.AccountResponse;
import com.xingyun.training.user.common.domain.dto.account.AccountDTO;
import com.xingyun.training.user.common.util.MaskUtil;
import com.xingyun.training.user.domain.aggregate.account.entity.AccountInfo;
import com.xingyun.training.user.domain.aggregate.account.root.Account;
import org.mapstruct.AfterMapping;
import org.mapstruct.Builder;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;
import org.mapstruct.MappingTarget;

/**
 * <p> @description 账号对象转换器：Domain -> DTO/Response，手机号脱敏。
 * <p> 不使用 java 表达式，统一在 @AfterMapping 中补脱敏/枚举转换，编译期可检查。
 *
 * @author : 训练项目组
 * @date : 2026-11-29
 **/
@Mapper(builder = @Builder(disableBuilder = true))
public interface AccountConverter {

    /** 静态转换器实例，直接通过 INSTANCE 使用，不交给 Spring 注入。 */
    AccountConverter INSTANCE = Mappers.getMapper(AccountConverter.class);

    /** 将账号聚合转换为对外响应对象（手机号脱敏）。 */
    @Mapping(target = "accountId", source = "id")
    @Mapping(target = "account", source = "accountInfo.account")
    @Mapping(target = "name", source = "accountInfo.name")
    @Mapping(target = "phone", ignore = true)
    @Mapping(target = "status", ignore = true)
    @Mapping(target = "role", ignore = true)
    AccountResponse toResponse(Account account);

    /** 将账号聚合转换为内部传输对象（手机号脱敏）。 */
    @Mapping(target = "accountId", source = "id")
    @Mapping(target = "account", source = "accountInfo.account")
    @Mapping(target = "name", source = "accountInfo.name")
    @Mapping(target = "phone", ignore = true)
    @Mapping(target = "status", ignore = true)
    @Mapping(target = "role", ignore = true)
    AccountDTO toDTO(Account account);

    /** 补齐 Response 的脱敏/枚举字段。 */
    @AfterMapping
    default void fillResponse(Account account, @MappingTarget AccountResponse response) {
        AccountInfo info = account.getAccountInfo();
        if (info != null) {
            response.setPhone(info.getPhone() == null ? null : MaskUtil.maskPhone(info.getPhone().getValue()));
            response.setStatus(info.getStatus() == null ? null : info.getStatus().getCode());
            response.setRole(info.getRole() == null ? null : info.getRole().name());
        }
    }

    /** 补齐 DTO 的脱敏/枚举字段。 */
    @AfterMapping
    default void fillDTO(Account account, @MappingTarget AccountDTO dto) {
        AccountInfo info = account.getAccountInfo();
        if (info != null) {
            dto.setPhone(info.getPhone() == null ? null : MaskUtil.maskPhone(info.getPhone().getValue()));
            dto.setStatus(info.getStatus() == null ? null : info.getStatus().getCode());
            dto.setRole(info.getRole() == null ? null : info.getRole().name());
        }
    }
}
