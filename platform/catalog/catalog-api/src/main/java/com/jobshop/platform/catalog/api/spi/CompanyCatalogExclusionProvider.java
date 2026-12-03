package com.jobshop.platform.catalog.api.spi;

import java.util.Set;

/**
 * Optional extension hook implemented by {@code company-core} so catalog browse endpoints can exclude
 * fields or job templates already assigned to the authenticated company administrator without introducing
 * a circular compile dependency from {@code catalog} to {@code company}.
 */
public interface CompanyCatalogExclusionProvider {
    Set<Long> getAssignedFieldIdsForCurrentCompany();

    Set<Long> getAssignedJobTemplateIdsForCurrentCompany();
}
