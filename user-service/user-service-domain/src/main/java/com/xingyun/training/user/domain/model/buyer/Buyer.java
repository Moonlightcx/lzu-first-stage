package com.xingyun.training.user.domain.model.buyer;

import com.xingyun.training.user.common.api.ErrorCode;
import com.xingyun.training.user.common.exception.BizException;
import com.xingyun.training.user.common.model.UserStatus;
import com.xingyun.training.user.domain.model.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * <p> @description 买家聚合根：关联账号，承载买家资料。
 *
 * @author : 训练项目组
 * @date : 2026-11-28
 **/
@Data
@EqualsAndHashCode(callSuper = true)
public class Buyer extends BaseEntity {

    /** 关联账号 id，一个账号只能有一个买家 */
    private Long accountId;
    /** 买家姓名 */
    private String name;
    /** 手机号 */
    private String phone;
    /** 启用/禁用 */
    private UserStatus status;
    /** 1 合作中，2 终止合作 */
    private Integer cooperationStatus;

    /**
     * 禁用买家不允许下单。
     */
    public void assertEnabled() {
        if (status == UserStatus.DISABLED) {
            throw new BizException(ErrorCode.FORBIDDEN, "买家已禁用");
        }
    }

    /**
     * 只更新传入的字段，null 表示不修改。
     */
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
