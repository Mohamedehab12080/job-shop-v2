package com.jobshop.platform.catalog.repository.jpa;

import com.jobshop.platform.catalog.model.entity.JobTemplate;
import org.springframework.data.jpa.repository.JpaRepository;

public interface JobTemplateJPARepository extends JpaRepository<JobTemplate, Long> {
}
