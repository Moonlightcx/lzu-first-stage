package com.xingyun.training.user.infrastructure.port.security;

import com.xingyun.training.user.domain.service.TokenService;
import com.xingyun.training.user.domain.aggregate.account.valueobject.LoginUser;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;

/**
 * <p> @description JWT 实现：HS256 签发/解析。
 *
 * @author : 训练项目组
 * @date : 2026-11-28
 **/
@Service
public class JwtTokenService implements TokenService {

    private final SecretKey key;
    private final long expireMinutes;

    public JwtTokenService(@Value("${app.jwt.secret}") String secret,
                           @Value("${app.jwt.expire-minutes:120}") long expireMinutes) {
        this.key = Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));
        this.expireMinutes = expireMinutes;
    }

    /**
     * 签发 JWT：subject=accountId，claims 带 userId/role/name/exp。
     */
    @Override
    public String issue(LoginUser loginUser) {
        long now = System.currentTimeMillis();
        return Jwts.builder()
                .subject(String.valueOf(loginUser.getAccountId()))
                .claim("userId", loginUser.getUserId())
                .claim("role", loginUser.getRole())
                .claim("name", loginUser.getName())
                .issuedAt(new Date(now))
                .expiration(new Date(now + expireMinutes * 60_000))
                .signWith(key)
                .compact();
    }

    /**
     * 解析并校验 JWT；签名/过期不合法会抛异常，由拦截器转 401。
     */
    @Override
    public LoginUser parse(String token) {
        Claims claims = Jwts.parser()
                .verifyWith(key)
                .build()
                .parseSignedClaims(token)
                .getPayload();
        Object userId = claims.get("userId");
        return new LoginUser(
                Long.valueOf(claims.getSubject()),
                userId == null ? null : ((Number) userId).longValue(),
                claims.get("role", String.class),
                claims.get("name", String.class)
        );
    }
}
