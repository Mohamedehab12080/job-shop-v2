package com.jobshop.platform.matching.repository.jpa;

import com.jobshop.platform.matching.model.entity.MatchAudit;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MatchAuditJPARepository extends JpaRepository<MatchAudit, Long> {
    List<MatchAudit> findByJobSeekerIdAndPostIdOrderByCreatedOnDesc(Long jobSeekerId, Long postId);
}
