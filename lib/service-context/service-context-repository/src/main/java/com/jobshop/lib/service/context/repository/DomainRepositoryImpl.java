package com.jobshop.lib.service.context.repository;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Repository;
import com.jobshop.lib.logger.annotation.LogClass;
import com.jobshop.lib.service.context.api.repository.DomainRepository;
import com.jobshop.lib.service.context.model.entity.SCDomain;
import com.jobshop.lib.service.context.model.filter.DomainSearchFilter;
import com.jobshop.lib.service.context.repository.jpa.DomainJPARepository;
import com.jobshop.lib.service.context.repository.query.DomainQueryBuilder;

import java.util.List;
import java.util.Optional;

@Repository
@LogClass
@AllArgsConstructor
public class DomainRepositoryImpl implements DomainRepository {
    private final DomainJPARepository domainJPARepository;
    private final DomainQueryBuilder queryBuilder;

    @Override
    public Optional<SCDomain> selectById(Integer id) {
        return domainJPARepository.findById(id);
    }

    @Override
    public List<SCDomain> selectAllByFilters(DomainSearchFilter searchFilter) {
        return queryBuilder.selectAllByFilters(searchFilter);
    }

    @Override
    public Long countAllByFilters(DomainSearchFilter searchFilter) {
        return queryBuilder.countAllByFilters(searchFilter);
    }
}