package com.jobshop.platform.user.api.repository;

import com.jobshop.platform.user.model.entity.VerificationToken;

import java.util.Optional;

public interface VerificationTokenRepository {
    VerificationToken insert(VerificationToken token);

    VerificationToken update(VerificationToken token);

    Optional<VerificationToken> selectByToken(String token);
}
