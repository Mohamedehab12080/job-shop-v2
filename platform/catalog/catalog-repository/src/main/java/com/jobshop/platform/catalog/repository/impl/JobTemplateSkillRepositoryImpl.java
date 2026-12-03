package com.jobshop.platform.catalog.repository.impl;

import com.jobshop.platform.catalog.api.repository.JobTemplateSkillRepository;
import com.jobshop.platform.catalog.model.entity.JobTemplateSkill;
import com.jobshop.platform.catalog.model.filter.JobTemplateSkillSearchFilter;
import com.jobshop.platform.catalog.repository.jpa.JobTemplateSkillJPARepository;
import com.jobshop.platform.catalog.repository.query.JobTemplateSkillQueryBuilder;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.Collection;
import java.util.Collections;
import java.util.List;

@Repository
@RequiredArgsConstructor
public class JobTemplateSkillRepositoryImpl implements JobTemplateSkillRepository {

    private final JobTemplateSkillJPARepository jpaRepository;
    private final JobTemplateSkillQueryBuilder queryBuilder;

    @Override
    public List<JobTemplateSkill> replaceForJobTemplate(Long jobTemplateId, List<JobTemplateSkill> mappings) {
        jpaRepository.deleteByJobTemplateId(jobTemplateId);
        jpaRepository.flush();
        if (mappings == null || mappings.isEmpty()) {
            return Collections.emptyList();
        }
        return jpaRepository.saveAll(mappings);
    }

    @Override
    public List<JobTemplateSkill> findByJobTemplateId(Long jobTemplateId) {
        return jpaRepository.findByJobTemplateId(jobTemplateId);
    }

    @Override
    public List<JobTemplateSkill> findByJobTemplateIds(Collection<Long> jobTemplateIds) {
        if (jobTemplateIds == null || jobTemplateIds.isEmpty()) {
            return Collections.emptyList();
        }
        return jpaRepository.findByJobTemplateIdIn(jobTemplateIds);
    }

    @Override
    public List<JobTemplateSkill> selectAllByFilters(JobTemplateSkillSearchFilter filter) {
        return queryBuilder.selectAllByFilters(filter != null ? filter : new JobTemplateSkillSearchFilter());
    }

    @Override
    public Long countAllByFilters(JobTemplateSkillSearchFilter filter) {
        return queryBuilder.countAllByFilters(filter != null ? filter : new JobTemplateSkillSearchFilter());
    }
}
