package com.xingyun.training.user.infrastructure.db.converter;

import com.xingyun.training.user.common.enums.account.UserStatusEnum;
import com.xingyun.training.user.common.enums.account.UserTypeEnum;
import com.xingyun.training.user.domain.aggregate.account.root.Account;
import com.xingyun.training.user.domain.aggregate.account.valueobject.Password;
import com.xingyun.training.user.domain.aggregate.account.valueobject.Phone;
import com.xingyun.training.user.infrastructure.db.entity.AccountPO;
import org.mapstruct.Builder;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

/**
 * <p> @description 账号 Domain <-> PO 转换器（MapStruct）。
 * <p> 密码/手机号/枚举通过 default 方法转换，避免在表达式里引用生成方法的参数名。
 *
 * @author : 训练项目组
 * @date : 2026-11-29
 **/
@Mapper(builder = @Builder(disableBuilder = true))
public interface AccountPOConverter {

    /** 静态转换器实例，直接通过 INSTANCE 使用，不交给 Spring 注入。 */
    AccountPOConverter INSTANCE = Mappers.getMapper(AccountPOConverter.class);


    /** 转换为 PO。 */
    @Mapping(target = "account", source = "accountInfo.account")
    @Mapping(target = "passwordHash", source = "accountInfo.password.hash")
    @Mapping(target = "name", source = "accountInfo.name")
    @Mapping(target = "phone", source = "accountInfo.phone.value")
    @Mapping(target = "status", source = "accountInfo.status")
    @Mapping(target = "role", source = "accountInfo.role")
    AccountPO toPO(Account account);

    /** 转换为领域对象。 */
    @Mapping(target = "accountInfo.accountId", source = "id")
    @Mapping(target = "accountInfo.account", source = "account")
    @Mapping(target = "accountInfo.password", source = "passwordHash")
    @Mapping(target = "accountInfo.name", source = "name")
    @Mapping(target = "accountInfo.phone", source = "phone")
    @Mapping(target = "accountInfo.status", source = "status")
    @Mapping(target = "accountInfo.role", source = "role")
    Account toDomain(AccountPO po);

    /** 将密码 hash 字符串转换为 Password 值对象。 */
    default Password toPassword(String hash) {
        return hash == null ? null : Password.of(hash);
    }

    /** 将手机号字符串转换为 Phone 值对象。 */
    default Phone toPhone(String phone) {
        return phone == null ? null : Phone.of(phone);
    }

    /** 将状态码转换为用户状态枚举。 */
    default UserStatusEnum toStatus(Integer code) {
        return UserStatusEnum.from(code);
    }

    /** 将用户状态枚举转换为状态码。 */
    default Integer fromStatus(UserStatusEnum status) {
        return status == null ? null : status.getCode();
    }

    /** 将角色字符串转换为用户角色枚举。 */
    default UserTypeEnum toRole(String role) {
        return role == null ? null : UserTypeEnum.valueOf(role);
    }

    /** 将用户角色枚举转换为角色字符串。 */
    default String fromRole(UserTypeEnum role) {
        return role == null ? null : role.name();
    }
}
