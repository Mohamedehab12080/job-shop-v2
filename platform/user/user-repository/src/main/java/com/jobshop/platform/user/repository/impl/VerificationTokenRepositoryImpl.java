package com.jobshop.platform.user.repository.impl;

import com.jobshop.lib.logger.annotation.LogClass;
import com.jobshop.platform.user.api.repository.VerificationTokenRepository;
import com.jobshop.platform.user.model.entity.VerificationToken;
import com.jobshop.platform.user.repository.jpa.VerificationTokenJPARepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
@LogClass
@RequiredArgsConstructor
public class VerificationTokenRepositoryImpl implements VerificationTokenRepository {
    private final VerificationTokenJPARepository jpaRepository;

    @Override
    public VerificationToken insert(VerificationToken token) {
        return jpaRepository.save(token);
    }

    @Override
    public VerificationToken update(VerificationToken token) {
        return jpaRepository.save(token);
    }

    @Override
    public Optional<VerificationToken> selectByToken(String token) {
        return jpaRepository.findByToken(token);
    }
}
