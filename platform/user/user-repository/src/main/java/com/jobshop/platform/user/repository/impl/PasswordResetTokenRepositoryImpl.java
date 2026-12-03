package com.jobshop.platform.user.repository.impl;

import com.jobshop.lib.logger.annotation.LogClass;
import com.jobshop.lib.sql.db.adapter.model.dto.PaginationInfo;
import com.jobshop.platform.user.api.repository.PasswordResetTokenRepository;
import com.jobshop.platform.user.model.entity.PasswordResetToken;
import com.jobshop.platform.user.model.filter.PasswordResetTokenSearchFilter;
import com.jobshop.platform.user.repository.jpa.PasswordResetTokenJPARepository;
import com.jobshop.platform.user.repository.query.PasswordResetTokenQueryBuilder;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
@LogClass
@RequiredArgsConstructor
public class PasswordResetTokenRepositoryImpl implements PasswordResetTokenRepository {

    private final PasswordResetTokenJPARepository jpaRepository;
    private final PasswordResetTokenQueryBuilder queryBuilder;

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
        if (token == null || token.isBlank()) {
            return Optional.empty();
        }
        return queryBuilder.selectAllByFilters(PasswordResetTokenSearchFilter.builder()
                        .token(token)
                        .pagination(PaginationInfo.builder().pageSize(1).build())
                        .build())
                .stream()
                .findFirst();
    }

    @Override
    public List<PasswordResetToken> selectAllByFilters(PasswordResetTokenSearchFilter filter) {
        return queryBuilder.selectAllByFilters(filter != null ? filter : new PasswordResetTokenSearchFilter());
    }

    @Override
    public Long countAllByFilters(PasswordResetTokenSearchFilter filter) {
        return queryBuilder.countAllByFilters(filter != null ? filter : new PasswordResetTokenSearchFilter());
    }
}
