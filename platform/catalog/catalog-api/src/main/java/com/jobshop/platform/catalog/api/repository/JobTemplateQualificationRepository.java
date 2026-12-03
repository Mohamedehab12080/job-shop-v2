package com.jobshop.platform.catalog.api.repository;

import com.jobshop.platform.catalog.model.entity.JobTemplateQualification;

import java.util.Collection;
import java.util.List;

public interface JobTemplateQualificationRepository {
    List<JobTemplateQualification> replaceForJobTemplate(Long jobTemplateId, List<JobTemplateQualification> mappings);

    List<JobTemplateQualification> findByJobTemplateId(Long jobTemplateId);

    List<JobTemplateQualification> findByJobTemplateIds(Collection<Long> jobTemplateIds);
}
