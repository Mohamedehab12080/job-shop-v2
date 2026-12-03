package com.jobshop.platform.user.api.repository;

import com.jobshop.platform.user.model.entity.PasswordResetToken;
import com.jobshop.platform.user.model.filter.PasswordResetTokenSearchFilter;

import java.util.List;
import java.util.Optional;

public interface PasswordResetTokenRepository {
    PasswordResetToken insert(PasswordResetToken token);

    PasswordResetToken update(PasswordResetToken token);

    Optional<PasswordResetToken> selectByToken(String token);

    List<PasswordResetToken> selectAllByFilters(PasswordResetTokenSearchFilter filter);

    Long countAllByFilters(PasswordResetTokenSearchFilter filter);
}
