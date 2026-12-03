package com.jobshop.platform.notification.model.enums;

import com.jobshop.lib.sql.db.adapter.model.interfaces.OrderAttributes;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.experimental.Accessors;

@Getter
@Accessors(fluent = true)
@AllArgsConstructor
public enum NotificationOrderAttribute implements OrderAttributes {
    ID("id", false),
    CREATED_ON("createdOn", false);

    private final String attributeName;
    private final Boolean isLocalized;
}
