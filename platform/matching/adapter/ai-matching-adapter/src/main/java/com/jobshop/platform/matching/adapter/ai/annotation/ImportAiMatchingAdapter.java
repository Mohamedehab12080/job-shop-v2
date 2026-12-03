package com.jobshop.platform.matching.adapter.ai.annotation;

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
@Import(ImportAiMatchingAdapter.Root.class)
public @interface ImportAiMatchingAdapter {

    @ComponentScan(basePackages = {"com.jobshop.platform.matching.adapter.ai"})
    class Root {
    }
}
