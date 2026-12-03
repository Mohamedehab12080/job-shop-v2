package com.jobshop.platform.file.model.filter;

import com.jobshop.lib.common.model.enums.AppLanguages;
import com.jobshop.lib.sql.db.adapter.model.dto.SearchFilter;
import com.jobshop.lib.sql.db.adapter.model.filter.CreationFilter;
import com.jobshop.lib.sql.db.adapter.model.interfaces.CreationFiltered;
import com.jobshop.lib.sql.db.adapter.model.interfaces.CreationFilteredBuilder;
import com.jobshop.lib.sql.db.adapter.model.interfaces.OrderAttributes;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;
import lombok.experimental.SuperBuilder;

import java.util.List;

@Data
@EqualsAndHashCode(callSuper = true)
@SuperBuilder
@AllArgsConstructor
@NoArgsConstructor
public class FileVersionSearchFilter extends SearchFilter<FileVersionSearchFilter.OrderByAttributes>
        implements CreationFiltered {
    private List<String> fids;
    private List<Long> fileIds;
    private List<String> fidVersions;
    private AppLanguages language;
    private CreationFilter creationFilter;

    @Getter
    @Accessors(fluent = true)
    @AllArgsConstructor
    public enum OrderByAttributes implements OrderAttributes {
        ID("item.id", false),
        VERSION("item.version", false),
        CREATION_DATE("item.creation.createdOn", false);

        private final String attributeName;
        private final Boolean isLocalized;
    }

    public abstract static class FileVersionSearchFilterBuilder<C extends FileVersionSearchFilter, B extends FileVersionSearchFilterBuilder<C, B>>
            extends SearchFilterBuilder<OrderByAttributes, C, B> implements CreationFilteredBuilder<B> {
        @Override
        public CreationFilter currentCreationFilter() {
            return creationFilter;
        }
    }
}
