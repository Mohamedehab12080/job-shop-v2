package com.jobshop.platform.matching.repository.impl;

import com.jobshop.platform.matching.api.repository.MatchAuditRepository;
import com.jobshop.platform.matching.model.entity.MatchAudit;
import com.jobshop.platform.matching.repository.jpa.MatchAuditJPARepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@RequiredArgsConstructor
public class MatchAuditRepositoryImpl implements MatchAuditRepository {
    private final MatchAuditJPARepository jpaRepository;

    @Override
    public MatchAudit insert(MatchAudit audit) {
        return jpaRepository.save(audit);
    }

    @Override
    public List<MatchAudit> selectByJobSeekerIdAndPostId(Long jobSeekerId, Long postId) {
        return jpaRepository.findByJobSeekerIdAndPostIdOrderByCreatedOnDesc(jobSeekerId, postId);
    }
}
