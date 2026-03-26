package com.myblog.util;

import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

@Component
public class JwtUtil {

    @Value("${jwt.secret}")
    private String secret;

    @Value("${jwt.expiration}")
    private Long expiration;

    private SecretKey getKey() {
        return Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));
    }

    public String generateToken(Long userId, String username, String role) {
        Map<String, Object> claims = new HashMap<>();
        claims.put("userId", userId);
        claims.put("username", username);
        claims.put("role", role);
        return Jwts.builder()
                .claims(claims)
                .issuedAt(new Date())
                .expiration(new Date(System.currentTimeMillis() + expiration))
                .signWith(getKey())
                .compact();
    }

    public Map<String, Object> parseToken(String token) {
        JwtParser parser = Jwts.parser().verifyWith(getKey()).build();
        Jws<Claims> jws = parser.parseSignedClaims(token);
        Map<String, Object> result = new HashMap<>();
        jws.getPayload().forEach(result::put);
        return result;
    }

    public boolean isExpired(String token) {
        try {
            Map<String, Object> claims = parseToken(token);
            Object expObj = claims.get("exp");
            if (expObj == null) return true;
            // exp 在 JWT 里是秒级时间戳（Long），转成毫秒比较
            long expMs = ((Number) expObj).longValue() * 1000L;
            return new Date(expMs).before(new Date());
        } catch (Exception e) {
            return true;
        }
    }
}
