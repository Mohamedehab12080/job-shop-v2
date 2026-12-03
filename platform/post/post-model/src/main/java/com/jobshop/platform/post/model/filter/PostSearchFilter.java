package com.jobshop.platform.post.model.filter;

import com.jobshop.lib.sql.db.adapter.model.dto.SearchFilter;
import com.jobshop.lib.sql.db.adapter.model.filter.CreationFilter;
import com.jobshop.lib.sql.db.adapter.model.interfaces.ActivationFiltered;
import com.jobshop.lib.sql.db.adapter.model.interfaces.CreationFiltered;
import com.jobshop.lib.sql.db.adapter.model.interfaces.CreationFilteredBuilder;
import com.jobshop.lib.sql.db.adapter.model.interfaces.SoftDeletionFiltered;
import com.jobshop.platform.post.model.enums.PostOrderAttribute;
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
public class PostSearchFilter extends SearchFilter<PostOrderAttribute>
        implements ActivationFiltered, SoftDeletionFiltered, CreationFiltered {

    private Long id;
    private Collection<Long> ids;
    private String title;
    private String location;
    private String employmentType;
    private Long companyId;
    private Long employerId;
    private Long fieldId;
    private Boolean isActive;
    private Boolean isDeleted;
    private CreationFilter creationFilter;

    public abstract static class PostSearchFilterBuilder<
            C extends PostSearchFilter,
            B extends PostSearchFilterBuilder<C, B>>
            extends SearchFilterBuilder<PostOrderAttribute, C, B>
            implements CreationFilteredBuilder<B> {

        @Override
        public CreationFilter currentCreationFilter() {
            return creationFilter;
        }
    }
}
