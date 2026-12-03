package com.jobshop.lib.sql.db.adapter.model.interfaces;

import com.jobshop.lib.sql.db.adapter.model.filter.CreationFilter;

import java.time.LocalDate;

/**
 * A search filter that holds a {@link CreationFilter} as {@code creationFilter}. The default accessors read and write its
 * attributes, so services keep calling {@code setCreatedOnFrom}, {@code setCreatedOnTo} and {@code setCreatedById}.
 */
public interface CreationFiltered {
    CreationFilter getCreationFilter();

    void setCreationFilter(CreationFilter creationFilter);

    default LocalDate getCreatedOnFrom() {
        return getCreationFilter() == null ? null : getCreationFilter().getCreatedOnFrom();
    }

    default void setCreatedOnFrom(LocalDate createdOnFrom) {
        creationFilter().setCreatedOnFrom(createdOnFrom);
    }

    default LocalDate getCreatedOnTo() {
        return getCreationFilter() == null ? null : getCreationFilter().getCreatedOnTo();
    }

    default void setCreatedOnTo(LocalDate createdOnTo) {
        creationFilter().setCreatedOnTo(createdOnTo);
    }

    default Long getCreatedById() {
        return getCreationFilter() == null ? null : getCreationFilter().getCreatedById();
    }

    default void setCreatedById(Long createdById) {
        creationFilter().setCreatedById(createdById);
    }

    private CreationFilter creationFilter() {
        if (getCreationFilter() == null)
            setCreationFilter(new CreationFilter());
        return getCreationFilter();
    }
}
