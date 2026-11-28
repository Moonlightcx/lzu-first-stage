package com.xingyun.training.user.domain.service;

public interface PasswordHasher {
    String encode(String raw);

    boolean matches(String raw, String hash);
}
