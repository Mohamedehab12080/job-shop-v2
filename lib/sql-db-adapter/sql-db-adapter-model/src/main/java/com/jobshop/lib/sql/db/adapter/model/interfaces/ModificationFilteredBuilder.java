package com.jobshop.lib.sql.db.adapter.model.interfaces;

import com.jobshop.lib.sql.db.adapter.model.filter.ModificationFilter;

import java.time.LocalDate;

/**
 * Implemented by the builder of a {@link ModificationFiltered} search filter. Its default methods set the attributes
 * of the {@link ModificationFilter} one at a time, so code that builds the search filter keeps calling
 * {@code .lastModifiedOnFrom(...)}, ...
 * <p>
 * Lombok generates {@code modificationFilter(ModificationFilter)}. The builder implements
 * {@code currentModificationFilter()} by returning its {@code modificationFilter} field; it cannot be named
 * {@code modificationFilter()}, because Lombok does not generate a builder method whose name is already taken.
 *
 * @param <B> the builder type
 */
public interface ModificationFilteredBuilder<B> {
    ModificationFilter currentModificationFilter();

    B modificationFilter(ModificationFilter modificationFilter);

    default B lastModifiedOnFrom(LocalDate lastModifiedOnFrom) {
        return modificationFilter(current().lastModifiedOnFrom(lastModifiedOnFrom).build());
    }

    default B lastModifiedOnTo(LocalDate lastModifiedOnTo) {
        return modificationFilter(current().lastModifiedOnTo(lastModifiedOnTo).build());
    }

    default B lastModifiedById(Long lastModifiedById) {
        return modificationFilter(current().lastModifiedById(lastModifiedById).build());
    }

    private ModificationFilter.ModificationFilterBuilder current() {
        ModificationFilter filter = currentModificationFilter();
        return filter == null ? ModificationFilter.builder() : filter.toBuilder();
    }
}
