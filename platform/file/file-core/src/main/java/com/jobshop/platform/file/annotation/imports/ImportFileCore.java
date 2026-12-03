package com.jobshop.platform.file.annotation.imports;

import com.jobshop.platform.file.annotation.config.FileConfig;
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
@Import(ImportFileCore.Root.class)
public @interface ImportFileCore {

    @Import({FileConfig.class})
    @ComponentScan(basePackages = {
            "com.jobshop.platform.file.core",
            "com.jobshop.platform.file.controller",
            "com.jobshop.platform.file.scheduler"
    })
    class Root {
    }
}
