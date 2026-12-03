package com.jobshop.platform.matching.repository.impl;

import com.jobshop.platform.matching.api.repository.MatchAuditRepository;
import com.jobshop.platform.matching.model.entity.MatchAudit;
import com.jobshop.platform.matching.model.filter.MatchAuditSearchFilter;
import com.jobshop.platform.matching.repository.jpa.MatchAuditJPARepository;
import com.jobshop.platform.matching.repository.query.MatchAuditQueryBuilder;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@RequiredArgsConstructor
public class MatchAuditRepositoryImpl implements MatchAuditRepository {
    private final MatchAuditJPARepository jpaRepository;
    private final MatchAuditQueryBuilder queryBuilder;

    @Override
    public MatchAudit insert(MatchAudit audit) {
        return jpaRepository.save(audit);
    }

    @Override
    public List<MatchAudit> selectByJobSeekerIdAndPostId(Long jobSeekerId, Long postId) {
        return jpaRepository.findByJobSeekerIdAndPostIdOrderByCreatedOnDesc(jobSeekerId, postId);
    }

    @Override
    public List<MatchAudit> selectAllByFilters(MatchAuditSearchFilter filter) {
        return queryBuilder.selectAllByFilters(filter != null ? filter : new MatchAuditSearchFilter());
    }

    @Override
    public Long countAllByFilters(MatchAuditSearchFilter filter) {
        return queryBuilder.countAllByFilters(filter != null ? filter : new MatchAuditSearchFilter());
    }
}
