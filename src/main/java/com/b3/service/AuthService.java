package com.b3.service;

import com.b3.entity.AppUser;
import com.b3.entity.UserToken;
import com.b3.repository.UserRepository;
import com.b3.repository.UserTokenRepository;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class AuthService {

    private final UserRepository userRepository;
    private final UserTokenRepository tokenRepository;

    public AuthService(UserRepository userRepository, UserTokenRepository tokenRepository) {
        this.userRepository = userRepository;
        this.tokenRepository = tokenRepository;
    }

    public void logout(String username){
        AppUser user = userRepository.findByUsername(username).orElseThrow();

        List<UserToken> activeTokens = tokenRepository.findAllByUserIdAndExpiredFalseAndRevokedFalse(user.getId());

        activeTokens.stream().forEach(token -> { token.setRevoked(true); token.setExpired(true); });

        tokenRepository.saveAll(activeTokens);

        SecurityContextHolder.clearContext();
    }
}

