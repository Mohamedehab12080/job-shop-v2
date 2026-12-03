package com.jobshop.lib.sql.db.adapter.model.interfaces;

import com.jobshop.lib.sql.db.adapter.model.filter.TitleFilter;

/**
 * A search filter that holds a {@link TitleFilter} as {@code titleFilter}. The default accessors read and write its
 * attributes, so services keep calling {@code setTitleEn}, {@code setTitleAr} and {@code setTitleSearch}.
 */
public interface TitleFiltered {
    TitleFilter getTitleFilter();

    void setTitleFilter(TitleFilter titleFilter);

    default String getTitleEn() {
        return getTitleFilter() == null ? null : getTitleFilter().getTitleEn();
    }

    default void setTitleEn(String titleEn) {
        titleFilter().setTitleEn(titleEn);
    }

    default String getTitleAr() {
        return getTitleFilter() == null ? null : getTitleFilter().getTitleAr();
    }

    default void setTitleAr(String titleAr) {
        titleFilter().setTitleAr(titleAr);
    }

    default String getTitleSearch() {
        return getTitleFilter() == null ? null : getTitleFilter().getTitleSearch();
    }

    default void setTitleSearch(String titleSearch) {
        titleFilter().setTitleSearch(titleSearch);
    }

    private TitleFilter titleFilter() {
        if (getTitleFilter() == null)
            setTitleFilter(new TitleFilter());
        return getTitleFilter();
    }
}
