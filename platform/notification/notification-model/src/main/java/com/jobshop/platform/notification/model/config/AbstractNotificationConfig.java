package com.jobshop.platform.notification.model.config;

import lombok.Data;

@Data
public abstract class AbstractNotificationConfig {
    private String fromAddress = "noreply@jobshop.local";
    private boolean emailEnabled = true;
}
