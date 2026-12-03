package com.jobshop.platform.catalog.api.service;

import com.jobshop.platform.catalog.model.entity.JobTemplate;
import com.jobshop.platform.catalog.model.generated.JobTemplateDTO;
import com.jobshop.platform.catalog.model.generated.JobTemplateVTO;
import com.jobshop.platform.catalog.model.generated.QualificationVTO;
import com.jobshop.platform.catalog.model.generated.SkillVTO;

import java.util.Collection;
import java.util.List;

public interface JobTemplateService {
    JobTemplateVTO createJobTemplate(JobTemplateDTO request);

    List<JobTemplateVTO> getJobTemplates(String query, Long fieldId, Boolean companyScope, int page, int size);

    JobTemplateVTO getJobTemplateById(Long id);

    List<SkillVTO> getJobTemplateSkills(Long jobTemplateId);

    List<QualificationVTO> getJobTemplateQualifications(Long jobTemplateId);

    JobTemplate getJobTemplateValidated(Long id);

    List<JobTemplate> getJobTemplatesValidated(Collection<Long> ids);

    List<String> getSkillNamesByJobTemplateId(Long jobTemplateId);
}
