package com.jobshop.platform.company.repository.impl;

import com.jobshop.platform.company.api.repository.CompanyProfileRepository;
import com.jobshop.platform.company.model.entity.CompanyProfile;
import com.jobshop.platform.company.model.filter.CompanyProfileSearchFilter;
import com.jobshop.platform.company.repository.jpa.CompanyProfileJPARepository;
import com.jobshop.platform.company.repository.query.CompanyProfileQueryBuilder;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class CompanyProfileRepositoryImpl implements CompanyProfileRepository {

    private final CompanyProfileJPARepository jpaRepository;
    private final CompanyProfileQueryBuilder queryBuilder;

    @Override
    public CompanyProfile insert(CompanyProfile entity) {
        return jpaRepository.save(entity);
    }

    @Override
    public CompanyProfile update(CompanyProfile entity) {
        return jpaRepository.save(entity);
    }

    @Override
    public Optional<CompanyProfile> selectByCompanyAdminId(Long companyAdminId) {
        return jpaRepository.findByCompanyAdminId(companyAdminId);
    }

    @Override
    public List<CompanyProfile> selectAllByFilters(CompanyProfileSearchFilter filter) {
        return queryBuilder.selectAllByFilters(filter != null ? filter : new CompanyProfileSearchFilter());
    }

    @Override
    public Long countAllByFilters(CompanyProfileSearchFilter filter) {
        return queryBuilder.countAllByFilters(filter != null ? filter : new CompanyProfileSearchFilter());
    }
}
