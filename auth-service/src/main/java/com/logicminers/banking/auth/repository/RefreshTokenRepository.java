package com.logicminers.banking.auth.repository;

import com.logicminers.banking.auth.entity.RefreshToken;
import com.logicminers.banking.auth.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface RefreshTokenRepository extends JpaRepository<RefreshToken, UUID> {

    Optional<RefreshToken> findByToken(String token);

    List<RefreshToken> findByUserAndRevokedFalse(User user);
    List<RefreshToken> findAllByUser(User user);

}