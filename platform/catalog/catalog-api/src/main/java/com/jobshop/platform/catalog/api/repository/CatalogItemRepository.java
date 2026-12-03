package com.jobshop.platform.catalog.api.repository;

import java.util.Collection;
import java.util.List;
import java.util.Optional;

public interface CatalogItemRepository<E, F> {
    E insert(E entity);

    E update(E entity);

    Optional<E> selectById(Long id);

    Optional<E> selectByTitleEnIgnoreCase(String titleEn);

    List<E> selectByIds(Collection<Long> ids);

    List<E> selectAllByFilters(F filter);

    long countAllByFilters(F filter);
}
