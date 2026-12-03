package com.jobshop.platform.catalog.repository.impl;

import com.jobshop.platform.catalog.api.repository.JobTemplateQualificationRepository;
import com.jobshop.platform.catalog.model.entity.JobTemplateQualification;
import com.jobshop.platform.catalog.repository.jpa.JobTemplateQualificationJPARepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.Collection;
import java.util.Collections;
import java.util.List;

@Repository
@RequiredArgsConstructor
public class JobTemplateQualificationRepositoryImpl implements JobTemplateQualificationRepository {

    private final JobTemplateQualificationJPARepository jpaRepository;

    @Override
    public List<JobTemplateQualification> replaceForJobTemplate(Long jobTemplateId, List<JobTemplateQualification> mappings) {
        jpaRepository.deleteByJobTemplateId(jobTemplateId);
        jpaRepository.flush();
        if (mappings == null || mappings.isEmpty()) {
            return Collections.emptyList();
        }
        return jpaRepository.saveAll(mappings);
    }

    @Override
    public List<JobTemplateQualification> findByJobTemplateId(Long jobTemplateId) {
        return jpaRepository.findByJobTemplateId(jobTemplateId);
    }

    @Override
    public List<JobTemplateQualification> findByJobTemplateIds(Collection<Long> jobTemplateIds) {
        if (jobTemplateIds == null || jobTemplateIds.isEmpty()) {
            return Collections.emptyList();
        }
        return jpaRepository.findByJobTemplateIdIn(jobTemplateIds);
    }
}
