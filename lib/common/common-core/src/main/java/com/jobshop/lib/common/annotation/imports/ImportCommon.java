package com.jobshop.lib.common.annotation.imports;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Import;

import java.lang.annotation.*;

@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
@Documented
@Import(ImportCommon.Root.class)
public @interface ImportCommon {

    @ComponentScan(basePackages = {"com.jobshop.lib.common.core"})
    class Root {
        // No mapper bean: Spring Boot 4 auto-configures one Jackson 3 JsonMapper (java.time support built in, ISO
        // dates by default) and applies spring.jackson.* to it. For a library-wide default, add a
        // JsonMapperBuilderCustomizer bean instead of a second mapper.
    }
}
