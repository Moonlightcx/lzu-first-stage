package com.xingyun.training.product.domain.service;

import com.xingyun.training.product.common.model.LoginUser;

/**
 * <p> @description Token 端口：签发与解析登录态。
 *
 * @author : 训练项目组
 * @date : 2026-11-28
 **/
public interface TokenService {
    String issue(LoginUser loginUser);
    LoginUser parse(String token);
}
