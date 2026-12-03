package com.jobshop.platform.matching.api.repository;

import com.jobshop.platform.matching.model.entity.MatchAudit;
import com.jobshop.platform.matching.model.filter.MatchAuditSearchFilter;

import java.util.List;

public interface MatchAuditRepository {
    MatchAudit insert(MatchAudit audit);

    List<MatchAudit> selectByJobSeekerIdAndPostId(Long jobSeekerId, Long postId);

    List<MatchAudit> selectAllByFilters(MatchAuditSearchFilter filter);

    Long countAllByFilters(MatchAuditSearchFilter filter);
}
