package com.jobshop.platform.jobseeker.annotation.imports;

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
@Import(ImportJobSeekerCore.Root.class)
public @interface ImportJobSeekerCore {

    @ComponentScan(basePackages = {
            "com.jobshop.platform.jobseeker.core",
            "com.jobshop.platform.jobseeker.controller"
    })
    class Root {
    }
}
