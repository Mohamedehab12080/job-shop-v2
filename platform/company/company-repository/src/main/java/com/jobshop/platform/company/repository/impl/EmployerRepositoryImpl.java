package com.jobshop.platform.company.repository.impl;

import com.jobshop.platform.company.api.repository.EmployerRepository;
import com.jobshop.platform.company.model.entity.Employer;
import com.jobshop.platform.company.model.filter.EmployerSearchFilter;
import com.jobshop.platform.company.repository.jpa.EmployerJPARepository;
import com.jobshop.platform.company.repository.query.EmployerQueryBuilder;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class EmployerRepositoryImpl implements EmployerRepository {

    private final EmployerJPARepository jpaRepository;
    private final EmployerQueryBuilder queryBuilder;

    @Override
    public Employer insert(Employer entity) {
        return jpaRepository.save(entity);
    }

    @Override
    public Employer update(Employer entity) {
        return jpaRepository.save(entity);
    }

    @Override
    public Optional<Employer> selectById(Long id) {
        return jpaRepository.findById(id);
    }

    @Override
    public Optional<Employer> selectByUserId(Long userId) {
        return jpaRepository.findByUserId(userId);
    }

    @Override
    public List<Employer> selectByCompanyAdminId(Long companyAdminId) {
        return jpaRepository.findByCompanyAdminIdAndSoftDeletionIsDeletedFalse(companyAdminId);
    }

    @Override
    public List<Employer> selectAllByFilters(EmployerSearchFilter filter) {
        return queryBuilder.selectAllByFilters(filter);
    }

    @Override
    public long countAllByFilters(EmployerSearchFilter filter) {
        return queryBuilder.countAllByFilters(filter);
    }
}
