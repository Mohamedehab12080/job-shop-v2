package com.jobshop.platform.application.annotation.imports;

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
@Import(ImportApplicationRepository.Root.class)
public @interface ImportApplicationRepository {

    @EnableJpaRepositories(basePackages = {"com.jobshop.platform.application.repository.jpa"})
    @EntityScan(basePackages = {"com.jobshop.platform.application.model.entity"})
    @ComponentScan(basePackages = {
            "com.jobshop.platform.application.repository.impl",
            "com.jobshop.platform.application.repository.query"
    })
    class Root {
    }
}
