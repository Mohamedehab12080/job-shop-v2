package com.jobshop.platform.catalog.model.enums;

import com.jobshop.lib.sql.db.adapter.model.interfaces.OrderAttributes;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.experimental.Accessors;

@Getter
@Accessors(fluent = true)
@AllArgsConstructor
public enum CatalogOrderAttribute implements OrderAttributes {
    ID("item.id", false),
    TITLE_EN("item.title.titleEn", false),
    CREATED_ON("item.creation.createdOn", false);

    private final String attributeName;
    private final Boolean isLocalized;
}
