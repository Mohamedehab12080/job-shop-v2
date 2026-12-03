package com.jobshop.platform.application.api.repository;

import com.jobshop.platform.application.model.entity.ApplicationQualification;
import com.jobshop.platform.application.model.filter.ApplicationQualificationSearchFilter;

import java.util.Collection;
import java.util.List;

public interface ApplicationQualificationRepository {
    List<ApplicationQualification> insertAll(List<ApplicationQualification> qualifications);

    List<ApplicationQualification> selectByApplicationId(Long applicationId);

    List<ApplicationQualification> selectByApplicationIds(Collection<Long> applicationIds);

    List<ApplicationQualification> selectAllByFilters(ApplicationQualificationSearchFilter filter);

    Long countAllByFilters(ApplicationQualificationSearchFilter filter);
}
