package com.jobshop.platform.application.model.filter;

import com.jobshop.lib.sql.db.adapter.model.dto.SearchFilter;
import com.jobshop.lib.sql.db.adapter.model.filter.CreationFilter;
import com.jobshop.lib.sql.db.adapter.model.interfaces.ActivationFiltered;
import com.jobshop.lib.sql.db.adapter.model.interfaces.CreationFiltered;
import com.jobshop.lib.sql.db.adapter.model.interfaces.CreationFilteredBuilder;
import com.jobshop.lib.sql.db.adapter.model.interfaces.OrderAttributes;
import com.jobshop.lib.sql.db.adapter.model.interfaces.SoftDeletionFiltered;
import com.jobshop.platform.application.model.enums.ApplicationStatus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;
import lombok.experimental.SuperBuilder;

@Data
@SuperBuilder
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class ApplicationSearchFilter extends SearchFilter<ApplicationSearchFilter.OrderByAttributes>
        implements ActivationFiltered, SoftDeletionFiltered, CreationFiltered {

    private Long id;
    private Long jobSeekerId;
    private Long postId;
    private ApplicationStatus status;
    private ApplicationStatus excludedStatus;
    private Integer minMatchPercentage;
    private Boolean isActive;
    private Boolean isDeleted;
    private CreationFilter creationFilter;

    @Getter
    @Accessors(fluent = true)
    @AllArgsConstructor
    public enum OrderByAttributes implements OrderAttributes {
        ID("item.id", false),
        MATCH_PERCENTAGE("item.matchPercentage", false),
        CREATION_DATE("item.creation.createdOn", false);

        private final String attributeName;
        private final Boolean isLocalized;
    }

    public abstract static class ApplicationSearchFilterBuilder<
            C extends ApplicationSearchFilter,
            B extends ApplicationSearchFilterBuilder<C, B>>
            extends SearchFilterBuilder<OrderByAttributes, C, B>
            implements CreationFilteredBuilder<B> {

        @Override
        public CreationFilter currentCreationFilter() {
            return creationFilter;
        }
    }
}
