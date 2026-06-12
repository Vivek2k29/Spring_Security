package com.SpringSecurity.SpringSecurity.security;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import org.springframework.stereotype.Service;

import java.util.Date;

@Service
public class JwtService {

    private static final String SECRET =
            "mysecretkeymysecretkeymysecretkeymysecretkey";

    public String generateToken(String email){

        return Jwts.builder()
                .subject(email)
                .issuedAt(new Date())
                .expiration(
                        new Date(
                                System.currentTimeMillis()
                                        + 1000 * 60 * 60
                        )
                )
                .signWith(
                        io.jsonwebtoken.security.Keys
                                .hmacShaKeyFor(
                                        SECRET.getBytes()
                                )
                )
                .compact();
    }

    public String extractUsername(String token){

        Claims claims = Jwts.parser()
                .verifyWith(
                        io.jsonwebtoken.security.Keys
                                .hmacShaKeyFor(
                                        SECRET.getBytes()
                                )
                )
                .build()
                .parseSignedClaims(token)
                .getPayload();

        return claims.getSubject();
    }
    public boolean validateToken(
            String token,
            String email){

        return extractUsername(token)
                .equals(email);
    }
}