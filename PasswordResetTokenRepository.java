package com.lumina.repository;

import com.lumina.entity.PasswordResetToken;
import com.lumina.entity.AppUser;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface PasswordResetTokenRepository extends JpaRepository<PasswordResetToken, Long> {
    Optional<PasswordResetToken> findByToken(String token);
    Optional<PasswordResetToken> findByUser(AppUser user);
    void deleteByUser(AppUser user);
}
