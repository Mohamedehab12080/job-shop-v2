package com.jobshop.platform.catalog.repository.impl;

import com.jobshop.platform.catalog.api.repository.JobTemplateRepository;
import com.jobshop.platform.catalog.model.entity.JobTemplate;
import com.jobshop.platform.catalog.model.filter.JobTemplateSearchFilter;
import com.jobshop.platform.catalog.repository.jpa.JobTemplateJPARepository;
import com.jobshop.platform.catalog.repository.query.JobTemplateQueryBuilder;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public class JobTemplateRepositoryImpl
        extends AbstractCatalogRepositoryImpl<JobTemplate, JobTemplateSearchFilter, JobTemplateJPARepository>
        implements JobTemplateRepository {

    private final JobTemplateJPARepository jpaRepository;

    public JobTemplateRepositoryImpl(JobTemplateJPARepository jpaRepository, JobTemplateQueryBuilder queryBuilder) {
        super(jpaRepository, queryBuilder);
        this.jpaRepository = jpaRepository;
    }

    @Override
    public Optional<JobTemplate> selectByTitleEnIgnoreCase(String titleEn) {
        return jpaRepository.findByTitleTitleEnIgnoreCaseAndSoftDeletionIsDeletedFalse(titleEn);
    }
}
