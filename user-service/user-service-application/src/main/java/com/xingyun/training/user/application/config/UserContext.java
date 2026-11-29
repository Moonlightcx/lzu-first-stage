package com.xingyun.training.user.application.config;

import com.xingyun.training.user.domain.aggregate.account.valueobject.LoginUser;

/**
 * <p> @description 当前登录用户上下文：ThreadLocal。
 *
 * @author : 训练项目组
 * @date : 2026-11-28
 **/
public final class UserContext {

    private static final ThreadLocal<LoginUser> HOLDER = new ThreadLocal<>();

    private UserContext() {
    }

    public static void set(LoginUser loginUser) {
        HOLDER.set(loginUser);
    }

    public static LoginUser get() {
        return HOLDER.get();
    }

    public static void clear() {
        HOLDER.remove();
    }
}
