package com.jobshop.lib.service.context.api.repository;

import com.jobshop.lib.service.context.model.entity.SCDomain;
import com.jobshop.lib.service.context.model.filter.DomainSearchFilter;

import java.util.List;
import java.util.Optional;

public interface DomainRepository {

    Optional<SCDomain> selectById(Integer id);

    List<SCDomain> selectAllByFilters(DomainSearchFilter searchFilter);

    Long countAllByFilters(DomainSearchFilter searchFilter);
}