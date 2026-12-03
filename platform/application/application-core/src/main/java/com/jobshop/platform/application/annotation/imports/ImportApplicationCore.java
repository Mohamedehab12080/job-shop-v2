package com.jobshop.platform.application.annotation.imports;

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
@Import(ImportApplicationCore.Root.class)
public @interface ImportApplicationCore {

    @ComponentScan(basePackages = {
            "com.jobshop.platform.application.core",
            "com.jobshop.platform.application.controller"
    })
    class Root {
    }
}
