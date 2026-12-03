package com.jobshop.platform.company.model.enums;

import com.jobshop.lib.sql.db.adapter.model.interfaces.OrderAttributes;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.experimental.Accessors;

@Getter
@Accessors(fluent = true)
@AllArgsConstructor
public enum CompanyOrderAttribute implements OrderAttributes {
    ID("item.id", false),
    COMPANY_NAME("item.companyName", false),
    CREATED_ON("item.creation.createdOn", false);

    private final String attributeName;
    private final Boolean isLocalized;
}
