package com.jobshop.platform.catalog.api.repository;

import com.jobshop.platform.catalog.model.entity.Qualification;
import com.jobshop.platform.catalog.model.filter.QualificationSearchFilter;

public interface QualificationRepository extends CatalogItemRepository<Qualification, QualificationSearchFilter> {
}
