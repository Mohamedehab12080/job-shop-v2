package com.jobshop.platform.notification.model.enums;

import com.jobshop.lib.common.model.interfaces.Domains;
import com.jobshop.lib.common.model.interfaces.Events;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.experimental.Accessors;

@Getter
@Accessors(fluent = true)
@AllArgsConstructor
public enum NotificationEvents implements Events {
    NOTIFICATION_CREATED(280101, NotificationDomains.NOTIFICATION);

    private final Integer id;
    private final Domains domain;
}
