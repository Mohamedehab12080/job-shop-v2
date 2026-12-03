package com.jobshop.platform.user.annotation.imports;

import com.jobshop.platform.user.annotation.config.UserConfig;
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
@Import(ImportUserCore.Root.class)
public @interface ImportUserCore {

    @Import({UserConfig.class})
    @ComponentScan(basePackages = {"com.jobshop.platform.user.core", "com.jobshop.platform.user.controller"})
    class Root {
    }
}
