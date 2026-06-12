package com.SpringSecurity.SpringSecurity.service;

import com.SpringSecurity.SpringSecurity.entity.RefreshToken;
import com.SpringSecurity.SpringSecurity.entity.User;
import com.SpringSecurity.SpringSecurity.repository.RefreshTokenRepository;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.UUID;

@Service
public class RefreshTokenService {

    private final RefreshTokenRepository repository;

    public RefreshTokenService(
            RefreshTokenRepository repository) {

        this.repository = repository;
    }

    public RefreshToken createRefreshToken(
            User user){

        RefreshToken refreshToken =
                new RefreshToken();

        refreshToken.setUser(user);

        refreshToken.setToken(
                UUID.randomUUID().toString()
        );

        refreshToken.setExpiryDate(
                Instant.now().plusSeconds(
                        7 * 24 * 60 * 60
                )
        );

        return repository.save(refreshToken);
    }
    public RefreshToken verifyToken(String token){

        RefreshToken refreshToken =
                repository.findByToken(token)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Refresh Token Not Found"
                                ));

        if(refreshToken.getExpiryDate()
                .isBefore(Instant.now())){

            repository.delete(refreshToken);

            throw new RuntimeException(
                    "Refresh Token Expired"
            );
        }

        return refreshToken;
    }
}