package com.xingyun.training.product.application.security;

import com.xingyun.training.product.common.model.LoginUser;

public final class UserContext {
    private static final ThreadLocal<LoginUser> HOLDER = new ThreadLocal<>();
    private UserContext() {}
    public static void set(LoginUser loginUser) { HOLDER.set(loginUser); }
    public static LoginUser get() { return HOLDER.get(); }
    public static void clear() { HOLDER.remove(); }
}
