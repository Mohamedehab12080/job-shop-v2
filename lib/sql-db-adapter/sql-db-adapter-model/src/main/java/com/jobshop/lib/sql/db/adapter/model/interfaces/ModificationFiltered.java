package com.jobshop.lib.sql.db.adapter.model.interfaces;

import com.jobshop.lib.sql.db.adapter.model.filter.ModificationFilter;

import java.time.LocalDate;

/**
 * A search filter that holds a {@link ModificationFilter} as {@code modificationFilter}. The default accessors read and
 * write its attributes, so services keep calling {@code setLastModifiedOnFrom}, {@code setLastModifiedOnTo} and
 * {@code setLastModifiedById}.
 */
public interface ModificationFiltered {
    ModificationFilter getModificationFilter();

    void setModificationFilter(ModificationFilter modificationFilter);

    default LocalDate getLastModifiedOnFrom() {
        return getModificationFilter() == null ? null : getModificationFilter().getLastModifiedOnFrom();
    }

    default void setLastModifiedOnFrom(LocalDate lastModifiedOnFrom) {
        modificationFilter().setLastModifiedOnFrom(lastModifiedOnFrom);
    }

    default LocalDate getLastModifiedOnTo() {
        return getModificationFilter() == null ? null : getModificationFilter().getLastModifiedOnTo();
    }

    default void setLastModifiedOnTo(LocalDate lastModifiedOnTo) {
        modificationFilter().setLastModifiedOnTo(lastModifiedOnTo);
    }

    default Long getLastModifiedById() {
        return getModificationFilter() == null ? null : getModificationFilter().getLastModifiedById();
    }

    default void setLastModifiedById(Long lastModifiedById) {
        modificationFilter().setLastModifiedById(lastModifiedById);
    }

    private ModificationFilter modificationFilter() {
        if (getModificationFilter() == null)
            setModificationFilter(new ModificationFilter());
        return getModificationFilter();
    }
}
