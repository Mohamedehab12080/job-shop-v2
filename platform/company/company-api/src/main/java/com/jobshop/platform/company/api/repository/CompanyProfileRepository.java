package com.jobshop.platform.company.api.repository;

import com.jobshop.platform.company.model.entity.CompanyProfile;
import com.jobshop.platform.company.model.filter.CompanyProfileSearchFilter;

import java.util.List;
import java.util.Optional;

public interface CompanyProfileRepository {
    CompanyProfile insert(CompanyProfile entity);

    CompanyProfile update(CompanyProfile entity);

    Optional<CompanyProfile> selectByCompanyAdminId(Long companyAdminId);

    List<CompanyProfile> selectAllByFilters(CompanyProfileSearchFilter filter);

    Long countAllByFilters(CompanyProfileSearchFilter filter);
}
