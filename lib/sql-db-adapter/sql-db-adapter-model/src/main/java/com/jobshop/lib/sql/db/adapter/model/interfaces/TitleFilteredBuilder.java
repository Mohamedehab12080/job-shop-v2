package com.jobshop.lib.sql.db.adapter.model.interfaces;

import com.jobshop.lib.sql.db.adapter.model.filter.TitleFilter;

/**
 * Implemented by the builder of a {@link TitleFiltered} search filter. Its default methods set the attributes
 * of the {@link TitleFilter} one at a time, so code that builds the search filter keeps calling
 * {@code .titleEn(...)}, ...
 * <p>
 * Lombok generates {@code titleFilter(TitleFilter)}. The builder implements {@code currentTitleFilter()} by
 * returning its {@code titleFilter} field; it cannot be named {@code titleFilter()}, because Lombok does not
 * generate a builder method whose name is already taken.
 *
 * @param <B> the builder type
 */
public interface TitleFilteredBuilder<B> {
    TitleFilter currentTitleFilter();

    B titleFilter(TitleFilter titleFilter);

    default B titleEn(String titleEn) {
        return titleFilter(current().titleEn(titleEn).build());
    }

    default B titleAr(String titleAr) {
        return titleFilter(current().titleAr(titleAr).build());
    }

    default B titleSearch(String titleSearch) {
        return titleFilter(current().titleSearch(titleSearch).build());
    }

    private TitleFilter.TitleFilterBuilder current() {
        TitleFilter filter = currentTitleFilter();
        return filter == null ? TitleFilter.builder() : filter.toBuilder();
    }
}
