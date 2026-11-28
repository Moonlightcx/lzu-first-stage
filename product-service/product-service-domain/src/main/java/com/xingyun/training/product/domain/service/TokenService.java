package com.xingyun.training.product.domain.service;

import com.xingyun.training.product.common.model.LoginUser;

public interface TokenService {
    String issue(LoginUser loginUser);
    LoginUser parse(String token);
}
