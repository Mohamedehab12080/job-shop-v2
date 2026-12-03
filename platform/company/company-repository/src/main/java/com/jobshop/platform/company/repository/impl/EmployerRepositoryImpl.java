package com.jobshop.platform.company.repository.impl;

import com.jobshop.lib.logger.annotation.LogClass;
import com.jobshop.lib.sql.db.adapter.model.dto.PaginationInfo;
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
@LogClass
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
        if (id == null) {
            return Optional.empty();
        }
        return jpaRepository.findById(id);
    }

    @Override
    public Optional<Employer> selectByUserId(Long userId) {
        if (userId == null) {
            return Optional.empty();
        }
        return queryBuilder.selectAllByFilters(EmployerSearchFilter.builder()
                        .userId(userId)
                        .pagination(PaginationInfo.builder().pageSize(1).build())
                        .build())
                .stream()
                .findFirst();
    }

    @Override
    public List<Employer> selectByCompanyAdminId(Long companyAdminId) {
        if (companyAdminId == null) {
            return List.of();
        }
        return queryBuilder.selectAllByFilters(EmployerSearchFilter.builder()
                .companyAdminId(companyAdminId)
                .isDeleted(false)
                .pagination(PaginationInfo.noPagination())
                .build());
    }

    @Override
    public List<Employer> selectAllByFilters(EmployerSearchFilter filter) {
        return queryBuilder.selectAllByFilters(filter != null ? filter : new EmployerSearchFilter());
    }

    @Override
    public long countAllByFilters(EmployerSearchFilter filter) {
        return queryBuilder.countAllByFilters(filter != null ? filter : new EmployerSearchFilter());
    }
}
