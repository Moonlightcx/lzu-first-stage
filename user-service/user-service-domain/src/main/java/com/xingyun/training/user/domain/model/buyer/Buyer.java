package com.xingyun.training.user.domain.model.buyer;

import com.xingyun.training.user.common.api.ErrorCode;
import com.xingyun.training.user.common.exception.BizException;
import com.xingyun.training.user.common.model.UserStatus;
import com.xingyun.training.user.domain.model.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
public class Buyer extends BaseEntity {

    private Long accountId;
    private String name;
    private String phone;
    private UserStatus status;
    private Integer cooperationStatus;

    public void assertEnabled() {
        if (status == UserStatus.DISABLED) {
            throw new BizException(ErrorCode.FORBIDDEN, "买家已禁用");
        }
    }

    public void updateProfile(String name, String phone, Integer cooperationStatus) {
        if (name != null && !name.isBlank()) {
            this.name = name;
        }
        if (phone != null && !phone.isBlank()) {
            this.phone = phone;
        }
        if (cooperationStatus != null) {
            this.cooperationStatus = cooperationStatus;
        }
    }
}
