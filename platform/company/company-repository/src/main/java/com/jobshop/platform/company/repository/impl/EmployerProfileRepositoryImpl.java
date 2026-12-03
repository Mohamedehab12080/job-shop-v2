package com.jobshop.platform.company.repository.impl;

import com.jobshop.platform.company.api.repository.EmployerProfileRepository;
import com.jobshop.platform.company.model.entity.EmployerProfile;
import com.jobshop.platform.company.model.filter.EmployerProfileSearchFilter;
import com.jobshop.platform.company.repository.jpa.EmployerProfileJPARepository;
import com.jobshop.platform.company.repository.query.EmployerProfileQueryBuilder;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class EmployerProfileRepositoryImpl implements EmployerProfileRepository {

    private final EmployerProfileJPARepository jpaRepository;
    private final EmployerProfileQueryBuilder queryBuilder;

    @Override
    public EmployerProfile insert(EmployerProfile entity) {
        return jpaRepository.save(entity);
    }

    @Override
    public EmployerProfile update(EmployerProfile entity) {
        return jpaRepository.save(entity);
    }

    @Override
    public Optional<EmployerProfile> selectByEmployerId(Long employerId) {
        return jpaRepository.findByEmployerId(employerId);
    }

    @Override
    public List<EmployerProfile> selectAllByFilters(EmployerProfileSearchFilter filter) {
        return queryBuilder.selectAllByFilters(filter != null ? filter : new EmployerProfileSearchFilter());
    }

    @Override
    public Long countAllByFilters(EmployerProfileSearchFilter filter) {
        return queryBuilder.countAllByFilters(filter != null ? filter : new EmployerProfileSearchFilter());
    }
}
