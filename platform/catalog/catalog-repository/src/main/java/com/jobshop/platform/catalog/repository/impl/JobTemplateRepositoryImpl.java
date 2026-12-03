package com.jobshop.platform.catalog.repository.impl;

import com.jobshop.platform.catalog.api.repository.JobTemplateRepository;
import com.jobshop.platform.catalog.model.entity.JobTemplate;
import com.jobshop.platform.catalog.model.filter.JobTemplateSearchFilter;
import com.jobshop.platform.catalog.repository.jpa.JobTemplateJPARepository;
import com.jobshop.platform.catalog.repository.query.JobTemplateQueryBuilder;
import org.springframework.stereotype.Repository;

@Repository
public class JobTemplateRepositoryImpl
        extends AbstractCatalogRepositoryImpl<JobTemplate, JobTemplateSearchFilter, JobTemplateJPARepository>
        implements JobTemplateRepository {

    public JobTemplateRepositoryImpl(JobTemplateJPARepository jpaRepository, JobTemplateQueryBuilder queryBuilder) {
        super(jpaRepository, queryBuilder);
    }

    @Override
    protected JobTemplateSearchFilter newFilter() {
        return new JobTemplateSearchFilter();
    }
}
