package com.jobshop.platform.notification.annotation.imports;

import com.jobshop.platform.notification.annotation.config.NotificationConfig;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Import;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
@Documented
@Import(ImportNotificationCore.Root.class)
public @interface ImportNotificationCore {

    @Import({NotificationConfig.class})
    @ComponentScan(basePackages = {
            "com.jobshop.platform.notification.core",
            "com.jobshop.platform.notification.controller",
            "com.jobshop.platform.notification.mq"
    })
    class Root {
    }
}
