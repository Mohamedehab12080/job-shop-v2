package com.jobshop.platform.notification.model.enums;

import com.jobshop.lib.common.model.interfaces.Domains;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.experimental.Accessors;

@Getter
@Accessors(fluent = true)
@AllArgsConstructor
public enum NotificationDomains implements Domains {
    NOTIFICATION(2801, NotificationDomains.NOTIFICATION_DESTINATION);

    public static final String NOTIFICATION_DESTINATION = "jobshop.platform.notification.notification";

    private final Integer id;
    private final String destination;
}
