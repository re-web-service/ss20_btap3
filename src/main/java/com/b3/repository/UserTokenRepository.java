package com.b3.repository;

import com.b3.entity.UserToken;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface UserTokenRepository extends JpaRepository<UserToken, Long> {
    Optional<UserToken> findByRefreshToken(String refreshToken);
    List<UserToken> findAllByUserIdAndExpiredFalseAndRevokedFalse(Long userId);
    Optional<UserToken> findById(Long id);
}

