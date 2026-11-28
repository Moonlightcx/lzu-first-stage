package com.xingyun.training.pay.domain.service;

import com.xingyun.training.pay.common.model.LoginUser;

public interface TokenService {
    String issue(LoginUser loginUser);
    LoginUser parse(String token);
}
