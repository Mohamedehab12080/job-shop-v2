package com.jobshop.platform.notification.annotation.config;

import com.jobshop.platform.notification.model.config.AbstractNotificationConfig;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Configuration
@ConfigurationProperties(prefix = "com.jobshop.platform.notification")
public class NotificationConfig extends AbstractNotificationConfig {
}
