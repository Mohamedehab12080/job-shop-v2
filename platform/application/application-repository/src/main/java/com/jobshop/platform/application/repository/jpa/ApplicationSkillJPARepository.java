package com.jobshop.platform.application.repository.jpa;

import com.jobshop.platform.application.model.entity.ApplicationSkill;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Collection;
import java.util.List;

public interface ApplicationSkillJPARepository extends JpaRepository<ApplicationSkill, Long> {
    List<ApplicationSkill> findByApplicationIdOrderByIdAsc(Long applicationId);

    List<ApplicationSkill> findByApplicationIdInOrderByIdAsc(Collection<Long> applicationIds);
}
