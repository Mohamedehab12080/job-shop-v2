package com.jobshop.platform.user.repository.impl;

import com.jobshop.lib.logger.annotation.LogClass;
import com.jobshop.lib.sql.db.adapter.model.dto.PaginationInfo;
import com.jobshop.platform.user.api.repository.VerificationTokenRepository;
import com.jobshop.platform.user.model.entity.VerificationToken;
import com.jobshop.platform.user.model.filter.VerificationTokenSearchFilter;
import com.jobshop.platform.user.repository.jpa.VerificationTokenJPARepository;
import com.jobshop.platform.user.repository.query.VerificationTokenQueryBuilder;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
@LogClass
@RequiredArgsConstructor
public class VerificationTokenRepositoryImpl implements VerificationTokenRepository {

    private final VerificationTokenJPARepository jpaRepository;
    private final VerificationTokenQueryBuilder queryBuilder;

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
        if (token == null || token.isBlank()) {
            return Optional.empty();
        }
        return queryBuilder.selectAllByFilters(VerificationTokenSearchFilter.builder()
                        .token(token)
                        .pagination(PaginationInfo.builder().pageSize(1).build())
                        .build())
                .stream()
                .findFirst();
    }

    @Override
    public List<VerificationToken> selectAllByFilters(VerificationTokenSearchFilter filter) {
        return queryBuilder.selectAllByFilters(filter != null ? filter : new VerificationTokenSearchFilter());
    }

    @Override
    public Long countAllByFilters(VerificationTokenSearchFilter filter) {
        return queryBuilder.countAllByFilters(filter != null ? filter : new VerificationTokenSearchFilter());
    }
}
