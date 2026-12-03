package com.jobshop.lib.sql.db.adapter.core.service;

import com.jobshop.lib.sql.db.adapter.api.service.AbstractQueryBuilderV2;
import com.jobshop.lib.sql.db.adapter.model.dto.PaginationInfo;
import com.jobshop.lib.sql.db.adapter.model.dto.QBCondition;
import com.jobshop.lib.sql.db.adapter.model.dto.SearchFilter;
import com.jobshop.lib.sql.db.adapter.model.dto.SortingInfo;
import com.jobshop.lib.sql.db.adapter.model.generated.OrderDirections;
import com.jobshop.lib.sql.db.adapter.model.interfaces.OrderAttributes;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;
import lombok.experimental.SuperBuilder;
import org.junit.jupiter.api.Test;

import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class SqlDbAdapterPaginationAndSortingTest {

    @Getter
    @Accessors(fluent = true)
    @AllArgsConstructor
    enum DummyOrderAttribute implements OrderAttributes {
        TITLE("item.title.title", true);

        private final String attributeName;
        private final Boolean isLocalized;
    }

    @SuperBuilder
    @NoArgsConstructor
    @EqualsAndHashCode(callSuper = true)
    static abstract class BaseDummyFilter extends SearchFilter<DummyOrderAttribute> {
    }

    @SuperBuilder
    @NoArgsConstructor
    @EqualsAndHashCode(callSuper = true)
    static class ConcreteDummyFilter extends BaseDummyFilter {
    }

    static class DummyQueryBuilder extends AbstractQueryBuilderV2<Object, ConcreteDummyFilter> {
        DummyQueryBuilder(EntityManager em) {
            super(em, null, Object.class, ConcreteDummyFilter.class);
        }

        @Override
        public List<QBCondition> evaluateWhereConditions(ConcreteDummyFilter filters) {
            return Collections.emptyList();
        }
    }

    @Test
    void noPaginationFactoryDisablesResultCap() {
        PaginationInfo unbounded = PaginationInfo.noPagination();
        assertTrue(unbounded.getNoPagination());
        assertTrue(unbounded.isValidPagination());
        assertFalse(unbounded.isApplied());
        assertNull(unbounded.getPageNum());
        assertNull(unbounded.getPageSize());

        PaginationInfo paged = PaginationInfo.builder().pageNum(1).pageSize(10).build();
        assertFalse(paged.getNoPagination());
        assertTrue(paged.isValidPagination());
        assertTrue(paged.isApplied());
    }

    @Test
    void sortingInfoResolvesOrderAttributeAcrossFilterHierarchyAndDefaultsLanguage() {
        SortingInfo<DummyOrderAttribute> sorting = new SortingInfo<>(DummyOrderAttribute.TITLE, OrderDirections.ASC);
        assertEquals(DummyOrderAttribute.TITLE, sorting.getOrderAttribute(ConcreteDummyFilter.class));

        SortingInfo<DummyOrderAttribute> invalid = new SortingInfo<>("NON_EXISTENT", OrderDirections.DESC);
        assertThrows(IllegalArgumentException.class, () -> invalid.getOrderAttribute(ConcreteDummyFilter.class));

        EntityManager em = mock(EntityManager.class);
        @SuppressWarnings("unchecked")
        TypedQuery<Object> typedQuery = mock(TypedQuery.class);
        when(em.createQuery(anyString(), eq(Object.class))).thenReturn(typedQuery);
        when(typedQuery.getResultList()).thenReturn(Collections.emptyList());

        ConcreteDummyFilter filter = ConcreteDummyFilter.builder()
                .pagination(PaginationInfo.noPagination())
                .sorting(sorting)
                .build();

        new DummyQueryBuilder(em).selectAllByFilters(filter);

        verify(em).createQuery(
                eq("SELECT  item FROM java.lang.Object item  ORDER BY item.title.titleEn ASC"),
                eq(Object.class)
        );
        verify(typedQuery, never()).setFirstResult(org.mockito.ArgumentMatchers.anyInt());
        verify(typedQuery, never()).setMaxResults(org.mockito.ArgumentMatchers.anyInt());
    }
}
