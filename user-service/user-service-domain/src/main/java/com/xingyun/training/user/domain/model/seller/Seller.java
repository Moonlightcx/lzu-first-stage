package com.xingyun.training.user.domain.model.seller;

import com.xingyun.training.user.common.api.ErrorCode;
import com.xingyun.training.user.common.exception.BizException;
import com.xingyun.training.user.common.model.UserStatus;
import com.xingyun.training.user.domain.model.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
public class Seller extends BaseEntity {

    private Long accountId;
    private String name;
    private String phone;
    private String shopName;
    private UserStatus status;

    public void assertEnabled() {
        if (status == UserStatus.DISABLED) {
            throw new BizException(ErrorCode.FORBIDDEN, "卖家已禁用");
        }
    }

    public void updateProfile(String name, String phone, String shopName) {
        if (name != null && !name.isBlank()) {
            this.name = name;
        }
        if (phone != null && !phone.isBlank()) {
            this.phone = phone;
        }
        if (shopName != null && !shopName.isBlank()) {
            this.shopName = shopName;
        }
    }
}
