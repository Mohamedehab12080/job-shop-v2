package com.jobshop.platform.catalog.core.service;

import com.jobshop.lib.common.model.exception.BusinessException;
import com.jobshop.lib.common.model.generated.DescriptionTO;
import com.jobshop.lib.common.model.generated.TitleTO;
import com.jobshop.lib.sql.db.adapter.model.dto.PaginationInfo;
import com.jobshop.lib.sql.db.adapter.model.dto.SortingInfo;
import com.jobshop.lib.sql.db.adapter.model.entity.Description;
import com.jobshop.lib.sql.db.adapter.model.entity.Title;
import com.jobshop.lib.sql.db.adapter.model.generated.OrderDirections;
import com.jobshop.platform.catalog.model.enums.CatalogErrors;
import com.jobshop.platform.catalog.model.enums.CatalogOrderAttribute;
import com.jobshop.platform.catalog.model.filter.AbstractCatalogSearchFilter;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;

final class CatalogSupport {

    private CatalogSupport() {
    }

    static Title normalizeTitle(TitleTO to) {
        String titleEn = to != null && to.getTitleEn() != null ? to.getTitleEn().trim() : "";
        String titleAr = to != null && to.getTitleAr() != null ? to.getTitleAr().trim() : titleEn;
        return Title.builder()
                .titleEn(titleEn)
                .titleAr(titleAr)
                .build();
    }

    static Description normalizeDescription(DescriptionTO to) {
        if (to == null) {
            return new Description();
        }
        return Description.builder()
                .descriptionEn(to.getDescriptionEn() != null ? to.getDescriptionEn().trim() : null)
                .descriptionAr(to.getDescriptionAr() != null ? to.getDescriptionAr().trim() : null)
                .build();
    }

    static void populateBrowseFilter(
            AbstractCatalogSearchFilter.AbstractCatalogSearchFilterBuilder<CatalogOrderAttribute, ?, ?> builder,
            String query,
            int page,
            int size,
            Set<Long> excludeIds
    ) {
        if (query != null && !query.isBlank()) {
            builder.titleSearch(query.trim());
        }
        if (excludeIds != null && !excludeIds.isEmpty()) {
            builder.excludeIds(excludeIds);
        }
        builder.isDeleted(false)
                .pagination(PaginationInfo.builder()
                        .pageNum(Math.max(0, page))
                        .pageSize(Math.min(Math.max(1, size), 100))
                        .build())
                .defaultSorting(new SortingInfo<>(CatalogOrderAttribute.TITLE_EN, OrderDirections.ASC));
    }

    static <T> List<T> resolveInOrder(
            Collection<Long> ids,
            Function<Collection<Long>, List<T>> fetcher,
            Function<T, Long> idExtractor,
            CatalogErrors notFoundError
    ) {
        if (ids == null || ids.isEmpty()) {
            return Collections.emptyList();
        }
        Set<Long> uniqueIds = ids.stream()
                .filter(Objects::nonNull)
                .collect(Collectors.toCollection(LinkedHashSet::new));
        if (uniqueIds.isEmpty()) {
            return Collections.emptyList();
        }
        Map<Long, T> byId = fetcher.apply(uniqueIds).stream()
                .collect(Collectors.toMap(idExtractor, Function.identity(), (a, b) -> a));

        List<T> ordered = new ArrayList<>(uniqueIds.size());
        for (Long id : uniqueIds) {
            T found = byId.get(id);
            if (found == null) {
                throw new BusinessException(notFoundError, id);
            }
            ordered.add(found);
        }
        return ordered;
    }
}
