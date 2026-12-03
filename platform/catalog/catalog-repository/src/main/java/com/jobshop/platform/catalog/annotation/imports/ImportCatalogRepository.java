package com.jobshop.platform.catalog.annotation.imports;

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
@Import(ImportCatalogRepository.Root.class)
public @interface ImportCatalogRepository {

    @EnableJpaRepositories(basePackages = {"com.jobshop.platform.catalog.repository.jpa"})
    @EntityScan(basePackages = {
            "com.jobshop.platform.catalog.model.entity",
            "com.jobshop.lib.user.adapter.model.entity"
    })
    @ComponentScan(basePackages = {"com.jobshop.platform.catalog.repository"})
    class Root {
    }
}
