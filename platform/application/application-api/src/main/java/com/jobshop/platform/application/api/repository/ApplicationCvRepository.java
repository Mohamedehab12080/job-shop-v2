package com.jobshop.platform.application.api.repository;

import com.jobshop.platform.application.model.entity.ApplicationCv;

import java.util.Collection;
import java.util.List;
import java.util.Optional;

public interface ApplicationCvRepository {
    ApplicationCv insert(ApplicationCv cv);

    Optional<ApplicationCv> selectByApplicationId(Long applicationId);

    List<ApplicationCv> selectByApplicationIds(Collection<Long> applicationIds);
}
