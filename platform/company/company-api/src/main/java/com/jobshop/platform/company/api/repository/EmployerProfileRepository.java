package com.jobshop.platform.company.api.repository;

import com.jobshop.platform.company.model.entity.EmployerProfile;
import com.jobshop.platform.company.model.filter.EmployerProfileSearchFilter;

import java.util.List;
import java.util.Optional;

public interface EmployerProfileRepository {
    EmployerProfile insert(EmployerProfile entity);

    EmployerProfile update(EmployerProfile entity);

    Optional<EmployerProfile> selectByEmployerId(Long employerId);

    List<EmployerProfile> selectAllByFilters(EmployerProfileSearchFilter filter);

    Long countAllByFilters(EmployerProfileSearchFilter filter);
}
