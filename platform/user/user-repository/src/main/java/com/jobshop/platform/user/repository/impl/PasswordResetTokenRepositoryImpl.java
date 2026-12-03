package com.jobshop.platform.user.repository.impl;

import com.jobshop.lib.logger.annotation.LogClass;
import com.jobshop.platform.user.api.repository.PasswordResetTokenRepository;
import com.jobshop.platform.user.model.entity.PasswordResetToken;
import com.jobshop.platform.user.repository.jpa.PasswordResetTokenJPARepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
@LogClass
@RequiredArgsConstructor
public class PasswordResetTokenRepositoryImpl implements PasswordResetTokenRepository {
    private final PasswordResetTokenJPARepository jpaRepository;

    @Override
    public PasswordResetToken insert(PasswordResetToken token) {
        return jpaRepository.save(token);
    }

    @Override
    public PasswordResetToken update(PasswordResetToken token) {
        return jpaRepository.save(token);
    }

    @Override
    public Optional<PasswordResetToken> selectByToken(String token) {
        return jpaRepository.findByToken(token);
    }
}
