package com.jobshop.platform.matching.api.repository;

import com.jobshop.platform.matching.model.entity.MatchAudit;

import java.util.List;

public interface MatchAuditRepository {
    MatchAudit insert(MatchAudit audit);

    List<MatchAudit> selectByJobSeekerIdAndPostId(Long jobSeekerId, Long postId);
}
