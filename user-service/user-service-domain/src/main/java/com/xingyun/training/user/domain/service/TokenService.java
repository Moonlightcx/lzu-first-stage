package com.xingyun.training.user.domain.service;

import com.xingyun.training.user.common.model.LoginUser;

public interface TokenService {
    String issue(LoginUser loginUser);

    LoginUser parse(String token);
}
