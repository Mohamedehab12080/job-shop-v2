package com.jobshop.lib.sql.db.adapter.model.interfaces;

import com.jobshop.lib.sql.db.adapter.model.filter.CreationFilter;

import java.time.LocalDate;

/**
 * Implemented by the builder of a {@link CreationFiltered} search filter. Its default methods set the attributes
 * of the {@link CreationFilter} one at a time, so code that builds the search filter keeps calling
 * {@code .createdOnFrom(...)}, ...
 * <p>
 * Lombok generates {@code creationFilter(CreationFilter)}. The builder implements {@code currentCreationFilter()} by
 * returning its {@code creationFilter} field; it cannot be named {@code creationFilter()}, because Lombok does not
 * generate a builder method whose name is already taken.
 *
 * @param <B> the builder type
 */
public interface CreationFilteredBuilder<B> {
    CreationFilter currentCreationFilter();

    B creationFilter(CreationFilter creationFilter);

    default B createdOnFrom(LocalDate createdOnFrom) {
        return creationFilter(current().createdOnFrom(createdOnFrom).build());
    }

    default B createdOnTo(LocalDate createdOnTo) {
        return creationFilter(current().createdOnTo(createdOnTo).build());
    }

    default B createdById(Long createdById) {
        return creationFilter(current().createdById(createdById).build());
    }

    private CreationFilter.CreationFilterBuilder current() {
        CreationFilter filter = currentCreationFilter();
        return filter == null ? CreationFilter.builder() : filter.toBuilder();
    }
}
