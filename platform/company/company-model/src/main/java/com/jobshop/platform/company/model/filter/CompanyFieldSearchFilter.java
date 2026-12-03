package com.jobshop.platform.company.model.filter;

import com.jobshop.lib.sql.db.adapter.model.dto.SearchFilter;
import com.jobshop.lib.sql.db.adapter.model.filter.CreationFilter;
import com.jobshop.lib.sql.db.adapter.model.interfaces.ActivationFiltered;
import com.jobshop.lib.sql.db.adapter.model.interfaces.CreationFiltered;
import com.jobshop.lib.sql.db.adapter.model.interfaces.CreationFilteredBuilder;
import com.jobshop.lib.sql.db.adapter.model.interfaces.OrderAttributes;
import com.jobshop.lib.sql.db.adapter.model.interfaces.SoftDeletionFiltered;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;
import lombok.experimental.SuperBuilder;

import java.util.Collection;

@Data
@SuperBuilder
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class CompanyFieldSearchFilter extends SearchFilter<CompanyFieldSearchFilter.OrderByAttributes>
        implements ActivationFiltered, SoftDeletionFiltered, CreationFiltered {

    private Long id;
    private Collection<Long> ids;
    private Long companyAdminId;
    private Long fieldId;
    private Boolean isActive;
    private Boolean isDeleted;
    private CreationFilter creationFilter;

    @Getter
    @Accessors(fluent = true)
    @AllArgsConstructor
    public enum OrderByAttributes implements OrderAttributes {
        ID("item.id", false),
        CREATION_DATE("item.creation.createdOn", false);

        private final String attributeName;
        private final Boolean isLocalized;
    }

    public abstract static class CompanyFieldSearchFilterBuilder<
            C extends CompanyFieldSearchFilter,
            B extends CompanyFieldSearchFilterBuilder<C, B>>
            extends SearchFilterBuilder<OrderByAttributes, C, B>
            implements CreationFilteredBuilder<B> {

        @Override
        public CreationFilter currentCreationFilter() {
            return creationFilter;
        }
    }
}
