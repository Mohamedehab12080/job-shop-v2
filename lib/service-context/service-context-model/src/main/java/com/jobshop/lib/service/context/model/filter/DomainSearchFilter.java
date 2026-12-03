package com.jobshop.lib.service.context.model.filter;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;
import lombok.experimental.Accessors;
import com.jobshop.lib.sql.db.adapter.model.dto.SearchFilter;
import com.jobshop.lib.sql.db.adapter.model.interfaces.OrderAttributes;

@Data
@EqualsAndHashCode(callSuper = true)
@SuperBuilder
//@NoArgsConstructor
//@AllArgsConstructor
public class DomainSearchFilter extends SearchFilter<DomainSearchFilter.OrderByAttributes> {

    @Getter
    @Accessors(fluent = true)
    @AllArgsConstructor
    public enum OrderByAttributes implements OrderAttributes {
        ;
        private final String attributeName;
        private final Boolean isLocalized;
    }
}