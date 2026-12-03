package com.jobshop.platform.catalog.repository.jpa;

import com.jobshop.platform.catalog.model.entity.JobTemplateSkill;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Collection;
import java.util.List;

public interface JobTemplateSkillJPARepository extends JpaRepository<JobTemplateSkill, Long> {
    List<JobTemplateSkill> findByJobTemplateId(Long jobTemplateId);

    List<JobTemplateSkill> findByJobTemplateIdIn(Collection<Long> jobTemplateIds);

    void deleteByJobTemplateId(Long jobTemplateId);
}
