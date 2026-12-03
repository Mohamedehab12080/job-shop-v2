package com.jobshop.platform.post.model.enums;

import com.jobshop.lib.sql.db.adapter.model.interfaces.OrderAttributes;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.experimental.Accessors;

@Getter
@Accessors(fluent = true)
@AllArgsConstructor
public enum PostOrderAttribute implements OrderAttributes {
    CREATED_ON("item.creation.createdOn", false),
    TITLE("item.title", false),
    LOCATION("item.location", false);

    private final String attributeName;
    private final Boolean isLocalized;
}
