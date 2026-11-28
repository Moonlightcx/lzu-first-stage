package com.xingyun.training.user.common.util;

/**
 * <p> @description 脱敏工具类。
 *
 * @author : 训练项目组
 * @date : 2026-11-28
 **/
public final class MaskUtil {

    private MaskUtil() {
    }

    public static String maskPhone(String phone) {
        if (phone == null || phone.length() < 7) {
            return phone;
        }
        return phone.substring(0, 3) + "****" + phone.substring(phone.length() - 4);
    }
}
