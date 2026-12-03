package com.jobshop.platform.matching.annotation.imports;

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
@Import(ImportMatchingCore.Root.class)
public @interface ImportMatchingCore {

    @ComponentScan(basePackages = {
            "com.jobshop.platform.matching.core",
            "com.jobshop.platform.matching.controller"
    })
    class Root {
    }
}
