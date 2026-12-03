package com.jobshop.platform.user.model.enums;

import com.jobshop.lib.sql.db.adapter.model.interfaces.OrderAttributes;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.experimental.Accessors;

@Getter
@Accessors(fluent = true)
@AllArgsConstructor
public enum UserOrderAttribute implements OrderAttributes {
    ID("id", false),
    EMAIL("email", false),
    USER_NAME("userName", false),
    CREATED_ON("creation.createdOn", false);

    private final String attributeName;
    private final Boolean isLocalized;
}
