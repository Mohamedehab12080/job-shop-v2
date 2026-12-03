package com.jobshop.platform.catalog.model.filter;

import com.jobshop.lib.sql.db.adapter.model.dto.SearchFilter;
import com.jobshop.lib.sql.db.adapter.model.filter.TitleFilter;
import com.jobshop.lib.sql.db.adapter.model.interfaces.ActivationFiltered;
import com.jobshop.lib.sql.db.adapter.model.interfaces.OrderAttributes;
import com.jobshop.lib.sql.db.adapter.model.interfaces.SoftDeletionFiltered;
import com.jobshop.lib.sql.db.adapter.model.interfaces.TitleFiltered;
import com.jobshop.lib.sql.db.adapter.model.interfaces.TitleFilteredBuilder;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

import java.util.Collection;

@Data
@SuperBuilder
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
public abstract class AbstractCatalogSearchFilter<S extends Enum<S> & OrderAttributes> extends SearchFilter<S>
        implements TitleFiltered, ActivationFiltered, SoftDeletionFiltered {

    private TitleFilter titleFilter;
    private Boolean isActive;
    private Boolean isDeleted;
    private Collection<Long> ids;
    private Collection<Long> excludeIds;

    public abstract static class AbstractCatalogSearchFilterBuilder<
            S extends Enum<S> & OrderAttributes,
            C extends AbstractCatalogSearchFilter<S>,
            B extends AbstractCatalogSearchFilterBuilder<S, C, B>>
            extends SearchFilterBuilder<S, C, B>
            implements TitleFilteredBuilder<B> {

        @Override
        public TitleFilter currentTitleFilter() {
            return titleFilter;
        }
    }
}
