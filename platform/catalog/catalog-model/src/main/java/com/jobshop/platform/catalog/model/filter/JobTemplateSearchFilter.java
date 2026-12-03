package com.jobshop.platform.catalog.model.filter;

import com.jobshop.platform.catalog.model.enums.CatalogOrderAttribute;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

@Data
@SuperBuilder
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class JobTemplateSearchFilter extends AbstractCatalogSearchFilter<CatalogOrderAttribute> {
    private Long fieldId;
}
