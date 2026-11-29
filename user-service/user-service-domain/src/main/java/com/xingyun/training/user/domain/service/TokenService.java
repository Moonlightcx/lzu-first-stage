package com.xingyun.training.user.domain.service;

import com.xingyun.training.user.domain.aggregate.account.valueobject.LoginUser;

/**
 * <p> @description Token 端口：签发与解析登录态。
 *
 * @author : 训练项目组
 * @date : 2026-11-28
 **/
public interface TokenService {
    /** 签发 token。 */
    String issue(LoginUser loginUser);
    /** 解析 token。 */

    LoginUser parse(String token);
}
