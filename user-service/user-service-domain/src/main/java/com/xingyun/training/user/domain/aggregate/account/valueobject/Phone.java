package com.xingyun.training.user.domain.aggregate.account.valueobject;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * <p> @description 手机号值对象：只保存号码，避免在领域对象中传裸字符串。
 *
 * @author : 训练项目组
 * @date : 2026-11-29
 **/
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Phone {

    /** 手机号 */
    private String value;

    /**
     * 根据手机号字符串构造手机号值对象。
     */
    public static Phone of(String value) {
        return new Phone(value);
    }
}
