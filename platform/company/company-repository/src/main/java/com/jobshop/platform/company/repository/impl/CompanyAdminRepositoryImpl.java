package com.jobshop.platform.company.repository.impl;

import com.jobshop.lib.logger.annotation.LogClass;
import com.jobshop.lib.sql.db.adapter.model.dto.PaginationInfo;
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
@LogClass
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
        if (id == null) {
            return Optional.empty();
        }
        return jpaRepository.findById(id);
    }

    @Override
    public Optional<CompanyAdmin> selectByUserId(Long userId) {
        if (userId == null) {
            return Optional.empty();
        }
        return queryBuilder.selectAllByFilters(CompanyAdminSearchFilter.builder()
                        .userId(userId)
                        .pagination(PaginationInfo.builder().pageSize(1).build())
                        .build())
                .stream()
                .findFirst();
    }

    @Override
    public boolean existsByCompanyNameIgnoreCase(String companyName) {
        if (companyName == null || companyName.isBlank()) {
            return false;
        }
        return queryBuilder.countAllByFilters(CompanyAdminSearchFilter.builder()
                .companyNameExact(companyName)
                .build()) > 0;
    }

    @Override
    public boolean existsByCompanyNameIgnoreCaseAndIdNot(String companyName, Long excludeId) {
        if (companyName == null || companyName.isBlank()) {
            return false;
        }
        return queryBuilder.countAllByFilters(CompanyAdminSearchFilter.builder()
                .companyNameExact(companyName)
                .excludeId(excludeId)
                .build()) > 0;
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
