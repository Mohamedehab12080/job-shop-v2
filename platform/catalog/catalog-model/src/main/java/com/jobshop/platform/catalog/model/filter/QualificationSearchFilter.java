package com.jobshop.platform.catalog.model.filter;

import com.jobshop.platform.catalog.model.enums.CatalogOrderAttribute;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

@Data
@SuperBuilder
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class QualificationSearchFilter extends AbstractCatalogSearchFilter<CatalogOrderAttribute> {
}
