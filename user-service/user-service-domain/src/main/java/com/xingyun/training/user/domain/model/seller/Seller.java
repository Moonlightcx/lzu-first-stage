package com.xingyun.training.user.domain.model.seller;

import com.xingyun.training.user.common.api.ErrorCode;
import com.xingyun.training.user.common.exception.BizException;
import com.xingyun.training.user.common.model.UserStatus;
import com.xingyun.training.user.domain.model.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * <p> @description 卖家聚合根：关联账号，承载卖家资料。
 *
 * @author : 训练项目组
 * @date : 2026-11-28
 **/
@Data
@EqualsAndHashCode(callSuper = true)
public class Seller extends BaseEntity {

    /** 关联账号 id，一个账号只能有一个卖家 */
    private Long accountId;
    /** 卖家姓名 */
    private String name;
    /** 手机号 */
    private String phone;
    /** 店铺名 */
    private String shopName;
    /** 启用/禁用 */
    private UserStatus status;

    /**
     * 禁用卖家不允许发布商品。
     */
    public void assertEnabled() {
        if (status == UserStatus.DISABLED) {
            throw new BizException(ErrorCode.FORBIDDEN, "卖家已禁用");
        }
    }

    /**
     * 只更新传入的字段，null 表示不修改。
     */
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
