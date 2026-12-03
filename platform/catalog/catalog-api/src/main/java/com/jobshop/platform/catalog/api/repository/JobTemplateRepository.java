package com.jobshop.platform.catalog.api.repository;

import com.jobshop.platform.catalog.model.entity.JobTemplate;
import com.jobshop.platform.catalog.model.filter.JobTemplateSearchFilter;

public interface JobTemplateRepository extends CatalogItemRepository<JobTemplate, JobTemplateSearchFilter> {
}
