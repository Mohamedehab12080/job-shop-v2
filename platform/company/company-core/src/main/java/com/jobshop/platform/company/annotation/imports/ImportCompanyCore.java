package com.jobshop.platform.company.annotation.imports;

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
@Import(ImportCompanyCore.Root.class)
public @interface ImportCompanyCore {

    @ComponentScan(basePackages = {
            "com.jobshop.platform.company.core",
            "com.jobshop.platform.company.controller"
    })
    class Root {
    }
}
