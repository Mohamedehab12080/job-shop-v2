package com.jobshop.platform.catalog.repository.impl;

import com.jobshop.lib.sql.db.adapter.api.service.AbstractQueryBuilderV2;
import com.jobshop.lib.sql.db.adapter.model.dto.PaginationInfo;
import com.jobshop.lib.sql.db.adapter.model.filter.TitleFilter;
import com.jobshop.platform.catalog.api.repository.CatalogItemRepository;
import com.jobshop.platform.catalog.model.enums.CatalogOrderAttribute;
import com.jobshop.platform.catalog.model.filter.AbstractCatalogSearchFilter;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

public abstract class AbstractCatalogRepositoryImpl<
        E,
        F extends AbstractCatalogSearchFilter<CatalogOrderAttribute>,
        J extends JpaRepository<E, Long>>
        implements CatalogItemRepository<E, F> {

    private final J jpaRepository;
    private final AbstractQueryBuilderV2<E, F> queryBuilder;

    protected AbstractCatalogRepositoryImpl(J jpaRepository, AbstractQueryBuilderV2<E, F> queryBuilder) {
        this.jpaRepository = jpaRepository;
        this.queryBuilder = queryBuilder;
    }

    protected abstract F newFilter();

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
        if (id == null) {
            return Optional.empty();
        }
        return jpaRepository.findById(id);
    }

    @Override
    public Optional<E> selectByTitleEnIgnoreCase(String titleEn) {
        if (titleEn == null || titleEn.isBlank()) {
            return Optional.empty();
        }
        F filter = newFilter();
        filter.setTitleFilter(TitleFilter.builder().titleEn(titleEn).build());
        filter.setIsDeleted(false);
        filter.setPagination(PaginationInfo.builder().pageSize(1).build());
        return queryBuilder.selectAllByFilters(filter).stream().findFirst();
    }

    @Override
    public List<E> selectByIds(Collection<Long> ids) {
        if (ids == null || ids.isEmpty()) {
            return Collections.emptyList();
        }
        F filter = newFilter();
        filter.setIds(ids);
        filter.setPagination(PaginationInfo.noPagination());
        return queryBuilder.selectAllByFilters(filter);
    }

    @Override
    public List<E> selectAllByFilters(F filter) {
        return queryBuilder.selectAllByFilters(filter != null ? filter : newFilter());
    }

    @Override
    public long countAllByFilters(F filter) {
        return queryBuilder.countAllByFilters(filter != null ? filter : newFilter());
    }
}
