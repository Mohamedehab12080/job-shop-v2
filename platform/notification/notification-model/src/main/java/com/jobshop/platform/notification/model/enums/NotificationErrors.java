package com.jobshop.platform.notification.model.enums;

import com.jobshop.lib.common.model.interfaces.Domains;
import com.jobshop.lib.common.model.interfaces.Errors;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.experimental.Accessors;

import static com.jobshop.platform.notification.model.enums.NotificationDomains.NOTIFICATION;

@Getter
@Accessors(fluent = true)
@AllArgsConstructor
public enum NotificationErrors implements Errors {
    NOTIFICATION_NOT_FOUND(NOTIFICATION, "0001", 404, "Notification {0} not found", "الإشعار غير موجود {0}"),
    NOTIFICATION_ACCESS_DENIED(NOTIFICATION, "0002", 403, "Caller does not own notification {0}", "لا تملك صلاحية الوصول إلى هذا الإشعار {0}");

    private final Domains domain;
    private final String code;
    private final int httpStatusCode;
    private final String messageEn;
    private final String messageAr;
}
