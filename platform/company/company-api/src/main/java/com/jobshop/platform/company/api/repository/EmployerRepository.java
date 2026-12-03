package com.jobshop.platform.company.api.repository;

import com.jobshop.platform.company.model.entity.Employer;
import com.jobshop.platform.company.model.filter.EmployerSearchFilter;

import java.util.List;
import java.util.Optional;

public interface EmployerRepository {
    Employer insert(Employer entity);

    Employer update(Employer entity);

    Optional<Employer> selectById(Long id);

    Optional<Employer> selectByUserId(Long userId);

    List<Employer> selectByCompanyAdminId(Long companyAdminId);

    List<Employer> selectAllByFilters(EmployerSearchFilter filter);

    long countAllByFilters(EmployerSearchFilter filter);
}
