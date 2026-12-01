package com.xingyun.training.user.application.config;

import com.xingyun.training.user.domain.aggregate.account.valueobject.UserContext;

/**
 * <p> @description 当前登录用户上下文：ThreadLocal。
 *
 * @author : 训练项目组
 * @date : 2026-11-28
 **/
public final class UserContextHolder {

    private static final ThreadLocal<UserContext> HOLDER = new ThreadLocal<>();

    private UserContextHolder() {
    }

    public static void set(UserContext loginUser) {
        HOLDER.set(loginUser);
    }

    public static UserContext get() {
        return HOLDER.get();
    }

    public static void clear() {
        HOLDER.remove();
    }
}
