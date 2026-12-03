package com.jobshop.platform.catalog.repository.jpa;

import com.jobshop.platform.catalog.model.entity.JobTemplate;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface JobTemplateJPARepository extends JpaRepository<JobTemplate, Long> {
    Optional<JobTemplate> findByTitleTitleEnIgnoreCaseAndSoftDeletionIsDeletedFalse(String titleEn);
}
