package backend.service;

import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import jakarta.inject.Singleton;
import java.security.Key;
import java.util.Date;
import java.util.Map;
import java.util.HashMap;

@Singleton
public class JWTToken {

    private final Key secretKey;
    private final long expirationMs = 86400000; // 24 часа

    public JWTToken() {
        // Используем секрет из конфигурации или дефолтный
        String secret = System.getenv("JWT_SECRET") != null ?
                System.getenv("JWT_SECRET") :
                "Jwt-Token-For-My-Laboratory-Work-4";

        // Проверяем длину секрета
        if (secret.length() < 32) {
            throw new IllegalArgumentException("Jwt-Token-For-My-Laboratory-Work-4");
        }

        this.secretKey = Keys.hmacShaKeyFor(secret.getBytes());
    }

    public String generateToken(String username, Long userId) {
        Map<String, Object> claims = new HashMap<>();
        claims.put("userId", userId);

        return Jwts.builder()
                .setClaims(claims)
                .setSubject(username)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + expirationMs))
                .signWith(secretKey, SignatureAlgorithm.HS256)
                .compact();
    }

    public Claims validateToken(String token) {
        try {
            return Jwts.parserBuilder()
                    .setSigningKey(secretKey)
                    .build()
                    .parseClaimsJws(token)
                    .getBody();
        } catch (Exception e) {
            throw new RuntimeException("Невалидный токен", e);
        }
    }

    public String getUsernameFromToken(String token) {
        return validateToken(token).getSubject();
    }

    public Long getUserIdFromToken(String token) {
        return validateToken(token).get("userId", Long.class);
    }
}