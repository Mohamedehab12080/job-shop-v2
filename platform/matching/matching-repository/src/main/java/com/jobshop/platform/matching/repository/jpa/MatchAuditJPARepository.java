package com.jobshop.platform.matching.repository.jpa;

import com.jobshop.platform.matching.model.entity.MatchAudit;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MatchAuditJPARepository extends JpaRepository<MatchAudit, Long> {
}
