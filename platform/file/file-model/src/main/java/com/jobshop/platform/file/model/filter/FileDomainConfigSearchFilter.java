package com.jobshop.platform.file.model.filter;

import com.jobshop.lib.sql.db.adapter.model.dto.SearchFilter;
import com.jobshop.lib.sql.db.adapter.model.interfaces.OrderAttributes;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;
import lombok.experimental.SuperBuilder;

@Data
@EqualsAndHashCode(callSuper = true)
@SuperBuilder
@AllArgsConstructor
@NoArgsConstructor
public class FileDomainConfigSearchFilter extends SearchFilter<FileDomainConfigSearchFilter.OrderByAttributes> {
    private Integer domainId;
    private String label;
    private String baseFolder;

    @Getter
    @Accessors(fluent = true)
    @AllArgsConstructor
    public enum OrderByAttributes implements OrderAttributes {
        DOMAIN_ID("item.domainId", false),
        LABEL("item.label", false);

        private final String attributeName;
        private final Boolean isLocalized;
    }
}
