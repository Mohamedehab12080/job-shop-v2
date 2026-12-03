package com.jobshop.platform.company.api.repository;

import com.jobshop.platform.company.model.entity.CompanyAdmin;
import com.jobshop.platform.company.model.filter.CompanyAdminSearchFilter;

import java.util.List;
import java.util.Optional;

public interface CompanyAdminRepository {
    CompanyAdmin insert(CompanyAdmin entity);

    CompanyAdmin update(CompanyAdmin entity);

    Optional<CompanyAdmin> selectById(Long id);

    Optional<CompanyAdmin> selectByUserId(Long userId);

    boolean existsByCompanyNameIgnoreCase(String companyName);

    boolean existsByCompanyNameIgnoreCaseAndIdNot(String companyName, Long excludeId);

    List<CompanyAdmin> selectAllByFilters(CompanyAdminSearchFilter filter);

    Long countAllByFilters(CompanyAdminSearchFilter filter);
}
