package com.jobshop.platform.catalog.repository.jpa;

import com.jobshop.platform.catalog.model.entity.JobTemplateQualification;
import org.springframework.data.jpa.repository.JpaRepository;

public interface JobTemplateQualificationJPARepository extends JpaRepository<JobTemplateQualification, Long> {
}
