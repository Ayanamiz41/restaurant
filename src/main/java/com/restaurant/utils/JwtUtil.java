package com.restaurant.utils;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Base64;
import java.util.Date;
import java.util.Map;

public class JwtUtil {

    /**
     * secretBase64: 必须是 Base64 编码的密钥字符串（至少 32 字节，解码后）
     */
    public static String createJWT(String secretBase64, long ttlMillis, Map<String, Object> claims) {
        byte[] keyBytes = Base64.getDecoder().decode(secretBase64);
        SecretKey key = Keys.hmacShaKeyFor(keyBytes); // 会自动校验长度

        long expMillis = System.currentTimeMillis() + ttlMillis;
        Date exp = new Date(expMillis);

        return Jwts.builder()
                .setClaims(claims)
                .setExpiration(exp)
                .signWith(key, SignatureAlgorithm.HS256)
                .compact();
    }

    public static Claims parseJWT(String secretBase64, String token) {
        byte[] keyBytes = Base64.getDecoder().decode(secretBase64);
        SecretKey key = Keys.hmacShaKeyFor(keyBytes);

        return Jwts.parserBuilder()
                .setSigningKey(key)
                .build()
                .parseClaimsJws(token)
                .getBody();
    }
}