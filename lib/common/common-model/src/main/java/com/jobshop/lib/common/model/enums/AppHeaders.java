package com.jobshop.lib.common.model.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.experimental.Accessors;

@AllArgsConstructor
@Getter
@Accessors(fluent = true)
public enum AppHeaders {
    AUTHORIZATION("Authorization", "Authorization"),
    CURRENT_USER_ID("Current-User-Id", "CurrentUserId"),

    EVENT_NAME("Event-Name", "EventName"),
    TRACE_ID("Trace-Id", "traceId"),

    DOMAIN_ID("Domain-Id", "domainId"),

    RECEIVED_EVENT_ID("Received-Event-Id", "receivedEventId"),

    PUBLISHED_ON("Published-On", "PublishedOn"),
    ACCEPT_LANGUAGE("Accept-Language", "AcceptLanguage"),

    X_JOBSHOP_SERVICE_AUTH("X-JobShop-Service-Auth", "xJobshopServiceAuth")
    ;
    public static final String EVENT_NAME_MQ_HEADER = "#{T(com.jobshop.lib.common.model.enums.AppHeaders).EVENT_NAME.mqHeader()}";
    public static final String AUTHORIZATION_MQ_HEADER = "#{T(com.jobshop.lib.common.model.enums.AppHeaders).AUTHORIZATION.mqHeader()}";

    public static final String TRACE_ID_REST_HEADER = "Trace-Id";

    public final String restHeader;
    private final String mqHeader;
}
