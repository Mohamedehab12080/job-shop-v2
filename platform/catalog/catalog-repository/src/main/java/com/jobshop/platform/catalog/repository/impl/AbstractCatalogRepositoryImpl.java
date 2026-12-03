package com.jobshop.platform.catalog.repository.impl;

import com.jobshop.lib.sql.db.adapter.api.service.AbstractQueryBuilderV2;
import com.jobshop.lib.sql.db.adapter.model.dto.SearchFilter;
import com.jobshop.platform.catalog.api.repository.CatalogItemRepository;
import com.jobshop.platform.catalog.model.enums.CatalogOrderAttribute;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

public abstract class AbstractCatalogRepositoryImpl<
        E,
        F extends SearchFilter<CatalogOrderAttribute>,
        J extends JpaRepository<E, Long>>
        implements CatalogItemRepository<E, F> {

    private final J jpaRepository;
    private final AbstractQueryBuilderV2<E, F> queryBuilder;

    protected AbstractCatalogRepositoryImpl(J jpaRepository, AbstractQueryBuilderV2<E, F> queryBuilder) {
        this.jpaRepository = jpaRepository;
        this.queryBuilder = queryBuilder;
    }

    @Override
    public E insert(E entity) {
        return jpaRepository.save(entity);
    }

    @Override
    public E update(E entity) {
        return jpaRepository.save(entity);
    }

    @Override
    public Optional<E> selectById(Long id) {
        return jpaRepository.findById(id);
    }

    @Override
    public List<E> selectByIds(Collection<Long> ids) {
        if (ids == null || ids.isEmpty()) {
            return Collections.emptyList();
        }
        return jpaRepository.findAllById(ids);
    }

    @Override
    public List<E> selectAllByFilters(F filter) {
        return queryBuilder.selectAllByFilters(filter);
    }

    @Override
    public long countAllByFilters(F filter) {
        return queryBuilder.countAllByFilters(filter);
    }
}
