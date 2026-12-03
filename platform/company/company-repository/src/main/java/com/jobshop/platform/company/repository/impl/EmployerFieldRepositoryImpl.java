package com.jobshop.platform.company.repository.impl;

import com.jobshop.platform.company.api.repository.EmployerFieldRepository;
import com.jobshop.platform.company.model.entity.EmployerField;
import com.jobshop.platform.company.model.filter.EmployerFieldSearchFilter;
import com.jobshop.platform.company.repository.jpa.EmployerFieldJPARepository;
import com.jobshop.platform.company.repository.query.EmployerFieldQueryBuilder;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.Collection;
import java.util.Collections;
import java.util.List;

@Repository
@RequiredArgsConstructor
public class EmployerFieldRepositoryImpl implements EmployerFieldRepository {

    private final EmployerFieldJPARepository jpaRepository;
    private final EmployerFieldQueryBuilder queryBuilder;

    @Override
    public List<EmployerField> replaceForEmployer(Long employerId, List<EmployerField> fields) {
        jpaRepository.deleteByEmployerId(employerId);
        jpaRepository.flush();
        if (fields == null || fields.isEmpty()) {
            return Collections.emptyList();
        }
        return jpaRepository.saveAll(fields);
    }

    @Override
    public void deleteByCompanyFieldId(Long companyFieldId) {
        jpaRepository.deleteByCompanyFieldId(companyFieldId);
        jpaRepository.flush();
    }

    @Override
    public void deleteByEmployerId(Long employerId) {
        jpaRepository.deleteByEmployerId(employerId);
        jpaRepository.flush();
    }

    @Override
    public List<EmployerField> findByEmployerId(Long employerId) {
        return jpaRepository.findByEmployerId(employerId);
    }

    @Override
    public List<EmployerField> findByEmployerIds(Collection<Long> employerIds) {
        if (employerIds == null || employerIds.isEmpty()) {
            return Collections.emptyList();
        }
        return jpaRepository.findByEmployerIdIn(employerIds);
    }

    @Override
    public boolean existsByEmployerIdAndCompanyFieldId(Long employerId, Long companyFieldId) {
        return jpaRepository.existsByEmployerIdAndCompanyFieldId(employerId, companyFieldId);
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
