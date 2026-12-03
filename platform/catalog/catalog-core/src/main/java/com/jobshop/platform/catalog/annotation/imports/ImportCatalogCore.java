package com.jobshop.platform.catalog.annotation.imports;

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
@Import(ImportCatalogCore.Root.class)
public @interface ImportCatalogCore {

    @ComponentScan(basePackages = {
            "com.jobshop.platform.catalog.core",
            "com.jobshop.platform.catalog.controller"
    })
    class Root {
    }
}
