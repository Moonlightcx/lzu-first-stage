package com.xingyun.training.user.domain.model.account;

import com.xingyun.training.user.domain.service.PasswordHasher;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Password {

    private String hash;

    public static Password of(String hash) {
        return new Password(hash);
    }

    public boolean matches(String raw, PasswordHasher hasher) {
        return hash != null && hasher.matches(raw, hash);
    }
}
