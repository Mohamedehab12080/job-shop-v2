package com.jobshop.platform.post.annotation.imports;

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
@Import(ImportPostCore.Root.class)
public @interface ImportPostCore {

    @ComponentScan(basePackages = {
            "com.jobshop.platform.post.core",
            "com.jobshop.platform.post.controller"
    })
    class Root {
    }
}
