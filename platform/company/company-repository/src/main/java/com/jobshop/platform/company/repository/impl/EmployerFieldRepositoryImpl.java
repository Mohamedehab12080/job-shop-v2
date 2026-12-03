package com.jobshop.platform.company.repository.impl;

import com.jobshop.lib.logger.annotation.LogClass;
import com.jobshop.lib.sql.db.adapter.model.dto.PaginationInfo;
import com.jobshop.platform.company.api.repository.EmployerFieldRepository;
import com.jobshop.platform.company.model.entity.EmployerField;
import com.jobshop.platform.company.model.filter.EmployerFieldSearchFilter;
import com.jobshop.platform.company.repository.jpa.EmployerFieldJPARepository;
import com.jobshop.platform.company.repository.query.EmployerFieldQueryBuilder;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.Collection;
import java.util.Collections;
import java.util.List;

@Repository
@LogClass
@RequiredArgsConstructor
public class EmployerFieldRepositoryImpl implements EmployerFieldRepository {

    private final EmployerFieldJPARepository jpaRepository;
    private final EmployerFieldQueryBuilder queryBuilder;

    @Override
    @Transactional
    public List<EmployerField> replaceForEmployer(Long employerId, List<EmployerField> fields) {
        deleteByEmployerId(employerId);
        if (fields == null || fields.isEmpty()) {
            return Collections.emptyList();
        }
        return jpaRepository.saveAll(fields);
    }

    @Override
    @Transactional
    public void deleteByCompanyFieldId(Long companyFieldId) {
        if (companyFieldId == null) {
            return;
        }
        List<EmployerField> existing = queryBuilder.selectAllByFilters(EmployerFieldSearchFilter.builder()
                .companyFieldId(companyFieldId)
                .pagination(PaginationInfo.noPagination())
                .build());
        if (!existing.isEmpty()) {
            jpaRepository.deleteAll(existing);
            jpaRepository.flush();
        }
    }

    @Override
    @Transactional
    public void deleteByEmployerId(Long employerId) {
        if (employerId == null) {
            return;
        }
        List<EmployerField> existing = queryBuilder.selectAllByFilters(EmployerFieldSearchFilter.builder()
                .employerId(employerId)
                .pagination(PaginationInfo.noPagination())
                .build());
        if (!existing.isEmpty()) {
            jpaRepository.deleteAll(existing);
            jpaRepository.flush();
        }
    }

    @Override
    public List<EmployerField> findByEmployerId(Long employerId) {
        if (employerId == null) {
            return List.of();
        }
        return queryBuilder.selectAllByFilters(EmployerFieldSearchFilter.builder()
                .employerId(employerId)
                .pagination(PaginationInfo.noPagination())
                .build());
    }

    @Override
    public List<EmployerField> findByEmployerIds(Collection<Long> employerIds) {
        if (employerIds == null || employerIds.isEmpty()) {
            return List.of();
        }
        return queryBuilder.selectAllByFilters(EmployerFieldSearchFilter.builder()
                .employerIds(employerIds)
                .pagination(PaginationInfo.noPagination())
                .build());
    }

    @Override
    public boolean existsByEmployerIdAndCompanyFieldId(Long employerId, Long companyFieldId) {
        if (employerId == null || companyFieldId == null) {
            return false;
        }
        return queryBuilder.countAllByFilters(EmployerFieldSearchFilter.builder()
                .employerId(employerId)
                .companyFieldId(companyFieldId)
                .build()) > 0;
    }

    @Override
    public List<EmployerField> selectAllByFilters(EmployerFieldSearchFilter filter) {
        return queryBuilder.selectAllByFilters(filter != null ? filter : new EmployerFieldSearchFilter());
    }

    @Override
    public Long countAllByFilters(EmployerFieldSearchFilter filter) {
        return queryBuilder.countAllByFilters(filter != null ? filter : new EmployerFieldSearchFilter());
    }
}
