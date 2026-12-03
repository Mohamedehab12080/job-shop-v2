package com.jobshop.platform.user.api.repository;

import com.jobshop.platform.user.model.entity.VerificationToken;
import com.jobshop.platform.user.model.filter.VerificationTokenSearchFilter;

import java.util.List;
import java.util.Optional;

public interface VerificationTokenRepository {
    VerificationToken insert(VerificationToken token);

    VerificationToken update(VerificationToken token);

    Optional<VerificationToken> selectByToken(String token);

    List<VerificationToken> selectAllByFilters(VerificationTokenSearchFilter filter);

    Long countAllByFilters(VerificationTokenSearchFilter filter);
}
