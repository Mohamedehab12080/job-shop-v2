package com.jobshop.platform.company.api.repository;

import com.jobshop.platform.company.model.entity.CompanyProfile;

import java.util.Optional;

public interface CompanyProfileRepository {
    CompanyProfile insert(CompanyProfile entity);

    CompanyProfile update(CompanyProfile entity);

    Optional<CompanyProfile> selectByCompanyAdminId(Long companyAdminId);
}
