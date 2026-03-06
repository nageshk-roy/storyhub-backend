package com.nagesh.storyhub.service;

import java.time.LocalDateTime;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.nagesh.storyhub.model.RefreshToken;
import com.nagesh.storyhub.model.UserModel;
import com.nagesh.storyhub.repository.RefreshTokenRepository;

@Service
public class RefreshTokenService {

	@Autowired
    private  RefreshTokenRepository refreshTokenRepository;

	@Transactional
    public RefreshToken createRefreshToken(UserModel user) {

    	RefreshToken token = new RefreshToken();
    	token.setToken(UUID.randomUUID().toString());
    	token.setExpiryDate(LocalDateTime.now().plusDays(7));
    	token.setUser(user);

    	return refreshTokenRepository.save(token);
    }
	@Transactional
    public RefreshToken verifyExpiration(RefreshToken token) {

        if (token.getExpiryDate().isBefore(LocalDateTime.now())) {
            refreshTokenRepository.delete(token);
            throw new RuntimeException("Refresh token expired");
        }

        return token;
    }
}