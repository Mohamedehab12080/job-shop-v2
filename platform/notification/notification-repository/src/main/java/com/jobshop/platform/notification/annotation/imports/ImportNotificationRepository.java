package com.jobshop.platform.notification.annotation.imports;

import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Import;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
@Documented
@Import(ImportNotificationRepository.Root.class)
public @interface ImportNotificationRepository {

    @EnableJpaRepositories(basePackages = {"com.jobshop.platform.notification.repository.jpa"})
    @EntityScan(basePackages = {"com.jobshop.platform.notification.model.entity"})
    @ComponentScan(basePackages = {"com.jobshop.platform.notification.repository"})
    class Root {
    }
}
