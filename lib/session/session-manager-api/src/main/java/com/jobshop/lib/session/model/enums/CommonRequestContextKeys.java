package com.jobshop.lib.session.model.enums;


import com.jobshop.lib.common.model.enums.AppLanguages;
import com.jobshop.lib.session.model.interfaces.RequestContextKeys;

import java.time.LocalDate;
import java.time.LocalDateTime;
import lombok.Getter;
import lombok.experimental.Accessors;

@Getter
@Accessors(fluent = true)
public enum CommonRequestContextKeys implements RequestContextKeys {
    // (title, data type, isList, isLogged)
    //Current User Attribute
    USER_ID("Current User Id", Long.class, false, true),
    ROLES_IDS("Current User Roles Ids", Integer.class, true, false),
    // secrets: never copied to the logs (isLogged = false)
    USER_TOKEN("Current User Token", String.class, false, false),
    BEARER_USER_TOKEN("Current User Token with Bearer", String.class, false, false),
    USERNAME("Current Username", String.class, false, true),
    USER_EMAIL("Current User Email", String.class, false, true),
    USER_MOBILE("Current User Mobile", String.class, false, true),
    USER_DEF_LANG("Current User Language", AppLanguages.class, false, true),

    //Request Attribute
    REQUEST_LANGUAGE("Current Language", AppLanguages.class, false, true),
    USER_AGENT("User Agent", String.class, false, true),
    REQUEST_TYPE("Request Type", String.class, false, true),
    REQUEST_DESTINATION("Request Destination", String.class, false, true),
    REQUEST_ID("Request Id", String.class, false, true),
    REQUEST_DATE("Request Date", LocalDate.class, false, true),
    CURRENT_EVENT_NAME("Current Event Name", String.class, false, true),
    CURRENT_EVENT_PUBLISHED_ON("Current Event Published On", LocalDateTime.class, false, true),
    CURRENT_DOMAIN_ID("Current Domain Id", Integer.class, false, true),
    CURRENT_RECEIVED_EVENT_ID("Received Event ID", Long.class, false, true),
    ;

    private final String title;
    private final Boolean isList;
    private final Class<?> dataType;
    private final Boolean isLogged;

    CommonRequestContextKeys(String title, Class<?> dataType, Boolean isList, Boolean isLogged) {
        this.title = title;
        this.dataType = dataType;
        this.isList = isList;
        this.isLogged = isLogged;
    }
}
