package com.quiz.quiz_service.util;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import org.springframework.stereotype.Component;

@Component
public class JwtUtil {

    private static final String SECRET_KEY = "SuperSecretKeyForJwtQuizApp2025SuperSecretKey"; // ⚠️ use same key as AUTH-SERVICE

    public static String extractUsername(String token) {
        Claims claims = Jwts.parser()
                .setSigningKey(SECRET_KEY.getBytes())
                .parseClaimsJws(token)
                .getBody();
        return claims.getSubject(); // username inside JWT "sub"
    }
}
