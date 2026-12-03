package com.jobshop.platform.company.repository.impl;

import com.jobshop.platform.company.api.repository.CompanyAdminRepository;
import com.jobshop.platform.company.model.entity.CompanyAdmin;
import com.jobshop.platform.company.model.filter.CompanyAdminSearchFilter;
import com.jobshop.platform.company.repository.jpa.CompanyAdminJPARepository;
import com.jobshop.platform.company.repository.query.CompanyAdminQueryBuilder;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class CompanyAdminRepositoryImpl implements CompanyAdminRepository {

    private final CompanyAdminJPARepository jpaRepository;
    private final CompanyAdminQueryBuilder queryBuilder;

    @Override
    public CompanyAdmin insert(CompanyAdmin entity) {
        return jpaRepository.save(entity);
    }

    @Override
    public CompanyAdmin update(CompanyAdmin entity) {
        return jpaRepository.save(entity);
    }

    @Override
    public Optional<CompanyAdmin> selectById(Long id) {
        return jpaRepository.findById(id);
    }

    @Override
    public Optional<CompanyAdmin> selectByUserId(Long userId) {
        return jpaRepository.findByUserId(userId);
    }

    @Override
    public boolean existsByCompanyNameIgnoreCase(String companyName) {
        return jpaRepository.existsByCompanyNameIgnoreCase(companyName);
    }

    @Override
    public boolean existsByCompanyNameIgnoreCaseAndIdNot(String companyName, Long excludeId) {
        return jpaRepository.existsByCompanyNameIgnoreCaseAndIdNot(companyName, excludeId);
    }

    @Override
    public List<CompanyAdmin> selectAllByFilters(CompanyAdminSearchFilter filter) {
        return queryBuilder.selectAllByFilters(filter != null ? filter : new CompanyAdminSearchFilter());
    }

    @Override
    public Long countAllByFilters(CompanyAdminSearchFilter filter) {
        return queryBuilder.countAllByFilters(filter != null ? filter : new CompanyAdminSearchFilter());
    }
}
