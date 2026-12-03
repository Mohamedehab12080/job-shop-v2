package com.jobshop.platform.catalog.api.repository;

import com.jobshop.platform.catalog.model.entity.JobTemplateSkill;

import java.util.Collection;
import java.util.List;

public interface JobTemplateSkillRepository {
    List<JobTemplateSkill> replaceForJobTemplate(Long jobTemplateId, List<JobTemplateSkill> mappings);

    List<JobTemplateSkill> findByJobTemplateId(Long jobTemplateId);

    List<JobTemplateSkill> findByJobTemplateIds(Collection<Long> jobTemplateIds);
}
