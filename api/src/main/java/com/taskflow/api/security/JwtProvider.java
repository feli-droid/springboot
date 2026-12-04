package com.taskflow.api.security;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.util.Date;

@Component
public class JwtProvider {

    private final Key signingKey;
    private final long expirationMs;

    public JwtProvider(@Value("${taskflow.security.jwt.secret}") String secret,
                       @Value("${taskflow.security.jwt.expiration-ms}") long expirationMs) {
        this.signingKey = Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));
        this.expirationMs = expirationMs;
    }

    // Firma y ensambla Header + Payload + Signature
    public String generateToken(String username, String role) {
        Date now = new Date();
        return Jwts.builder()
                .setSubject(username)                                  // "sub"
                .claim("role", role)                                   // "role"
                .setIssuedAt(now)                                      // "iat"
                .setExpiration(new Date(now.getTime() + expirationMs)) // "exp"
                .signWith(signingKey, SignatureAlgorithm.HS256)
                .compact();
    }

    // Consigna 1: recalcula la firma y verifica que no esté vencido
    public boolean validateToken(String token) {
        try {
            getClaims(token);   // si la firma no coincide o expiró, lanza excepción
            return true;
        } catch (JwtException | IllegalArgumentException e) {
            return false;
        }
    }

    public String getUsernameFromToken(String token) {
        return getClaims(token).getSubject();
    }

    private Claims getClaims(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(signingKey)
                .build()
                .parseClaimsJws(token)
                .getBody();
    }
}