package com.primeraApi.primeraApi.utils;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtBuilder;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import java.security.Key;
import org.springframework.beans.factory.annotation.Autowired;
import com.primeraApi.primeraApi.config.JwtProperties;
import org.springframework.stereotype.Component;

import java.nio.charset.StandardCharsets;
import java.util.Date;

/**
 * Utility class for creating and validating JWT tokens (compatible con jjwt 0.9.1).
 */
@Component
public class JWTUtil {

    @Autowired
    private JwtProperties jwtProperties;

    /**
     * Crea un nuevo JWT.
     */
    public String create(String id, String subject) {
        long nowMillis = System.currentTimeMillis();
        Date now = new Date(nowMillis);

    Key key = Keys.hmacShaKeyFor(jwtProperties.getSecret().getBytes(StandardCharsets.UTF_8));

    JwtBuilder builder = Jwts.builder()
        .setId(id)
        .setIssuedAt(now)
        .setSubject(subject)
        .setIssuer(jwtProperties.getIssuer())
        .signWith(key, SignatureAlgorithm.HS256);

    if (jwtProperties.getTtlMillis() > 0) {
        long expMillis = nowMillis + jwtProperties.getTtlMillis();
        builder.setExpiration(new Date(expMillis));
    }

    return builder.compact();
    }

    /**
     * Devuelve los claims del JWT.
     */
    private Claims getAllClaims(String token) {
        if (token == null || token.trim().isEmpty() || token.equalsIgnoreCase("null") || token.equalsIgnoreCase("undefined")) {
            throw new IllegalArgumentException("Token JWT vacío o inválido");
        }
        Key key = Keys.hmacShaKeyFor(jwtProperties.getSecret().getBytes(StandardCharsets.UTF_8));
        return Jwts.parserBuilder()
                .setSigningKey(key)
                .build()
                .parseClaimsJws(token)
                .getBody();
    }

    public String getSubject(String token) {
        return getAllClaims(token).getSubject();
    }

    public String getId(String token) {
        return getAllClaims(token).getId();
    }

    public Date getExpiration(String token) {
        return getAllClaims(token).getExpiration();
    }

    public boolean validateToken(String token) {
        try {
            Claims claims = getAllClaims(token);
            return claims.getExpiration() == null || claims.getExpiration().after(new Date());
        } catch (Exception e) {
            return false;
        }
    }
}
