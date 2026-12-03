package com.jobshop.platform.catalog.repository.jpa;

import com.jobshop.platform.catalog.model.entity.JobTemplateQualification;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Collection;
import java.util.List;

public interface JobTemplateQualificationJPARepository extends JpaRepository<JobTemplateQualification, Long> {
    List<JobTemplateQualification> findByJobTemplateId(Long jobTemplateId);

    List<JobTemplateQualification> findByJobTemplateIdIn(Collection<Long> jobTemplateIds);

    void deleteByJobTemplateId(Long jobTemplateId);
}
