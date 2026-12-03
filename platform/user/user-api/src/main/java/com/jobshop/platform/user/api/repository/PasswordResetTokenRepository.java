package com.jobshop.platform.user.api.repository;

import com.jobshop.platform.user.model.entity.PasswordResetToken;

import java.util.Optional;

public interface PasswordResetTokenRepository {
    PasswordResetToken insert(PasswordResetToken token);

    PasswordResetToken update(PasswordResetToken token);

    Optional<PasswordResetToken> selectByToken(String token);
}
