package com.jobshop.platform.application.model.filter;

import com.jobshop.lib.sql.db.adapter.model.dto.SearchFilter;
import com.jobshop.lib.sql.db.adapter.model.interfaces.OrderAttributes;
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
public class ApplicationQualificationSearchFilter extends SearchFilter<ApplicationQualificationSearchFilter.OrderByAttributes> {

    private Long applicationId;
    private Collection<Long> applicationIds;
    private Long qualificationId;
    private Boolean matched;

    @Getter
    @Accessors(fluent = true)
    @AllArgsConstructor
    public enum OrderByAttributes implements OrderAttributes {
        ID("item.id", false),
        QUALIFICATION_NAME("item.qualificationName", false);

        private final String attributeName;
        private final Boolean isLocalized;
    }
}
